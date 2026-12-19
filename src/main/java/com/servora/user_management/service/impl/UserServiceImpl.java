package com.servora.user_management.service.impl;

import com.servora.core_service.enums.AccountStatus;
import com.servora.core_service.enums.ApiResponseCode;
import com.servora.core_service.enums.RoleType;
import com.servora.core_service.exception.ApiException;
import com.servora.user_management.dto.request.CustomerProfileRequest;
import com.servora.user_management.dto.request.RegisterCustomer;
import com.servora.user_management.dto.response.UserResponse;
import com.servora.user_management.entiry.Role;
import com.servora.user_management.entiry.Users;
import com.servora.user_management.mapper.UserMapper;
import com.servora.user_management.repo.UserRepo;
import com.servora.user_management.service.CustomerService;
import com.servora.user_management.service.ProviderService;
import com.servora.user_management.service.RoleService;
import com.servora.user_management.service.UserService;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

@Service
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepo userRepo;
    private final UserMapper userMapper;
    private final CustomerService customerService;
    private final ProviderService providerService;
    private final RoleService roleService;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepo userRepo,
                           UserMapper userMapper,
                           CustomerService customerService,
                           ProviderService providerService,
                           RoleService roleService,
                           BCryptPasswordEncoder passwordEncoder){
        this.userRepo=userRepo;
        this.userMapper=userMapper;
        this.customerService=customerService;
        this.providerService=providerService;
        this.roleService=roleService;
        this.passwordEncoder=passwordEncoder;
    }

    @Transactional
    @Override
    public UserResponse registerCustomer(RegisterCustomer registerCustomer) {
        log.info("Request received for customer registration for: {}",registerCustomer.email());
        validateUser(registerCustomer);
        Users user= userMapper.toEntity(registerCustomer);
        user.setStatus(AccountStatus.ACTIVE);
        assignRolesToUser(user, RoleType.CUSTOMER);
        user.setPassword(passwordEncoder.encode(registerCustomer.password()));
        user.setCreatedAt(OffsetDateTime.now());
        Users savedUser = userRepo.save(user);
        log.info("customer saved into user table successfully:{}",registerCustomer.email());
        CustomerProfileRequest profileRequest=CustomerProfileRequest.builder()
                .email(registerCustomer.email())
                .firstName(registerCustomer.firstName())
                .lastName(registerCustomer.lastName())
                .userId(savedUser.getId())
                .build();
        customerService.registerCustomer(profileRequest);

        return userMapper.toResponse(user);
    }

    @Override
    public UserResponse getUserByEmail(String email){
        Optional<Users> user=userRepo.findByEmail(email);
        if(user.isPresent()){
            return userMapper.toResponse(user.get());
        }
        throw new ApiException(ApiResponseCode.USER_NOT_FOUND,"user not found for: "+email);
    }

    private void validateUser(RegisterCustomer registerCustomer){
        log.warn("validating customer for: {}",registerCustomer.email());
        if(! registerCustomer.password().equals(registerCustomer.conformPassword())){
            log.error("customer already exist with email: {}",registerCustomer.email());
            throw new ApiException(ApiResponseCode.PASSWORD_CONFORM_PASSWORD_MISMATCH);
        }
        Optional<Users> userByMobile = userRepo.findByMobile(registerCustomer.mobile());
        if(userByMobile.isPresent()){
            log.error("customer already exist with phone: {}",registerCustomer.mobile());
            throw new ApiException(ApiResponseCode.CUSTOMER_MOBILE_ALREADY_EXIST);
        }
        Optional<Users> userByEmail= userRepo.findByEmail(registerCustomer.email());
        if(userByEmail.isPresent()){
            throw new ApiException(ApiResponseCode.CUSTOMER_EMAIL_ALREADY_EXIST);
        }
    }

    private void assignRolesToUser(Users user, RoleType roleType){
        Set<Role> roles=new HashSet<>();
        log.info("Assigning role:{} to user:{}",roleType,user.getEmail());
        Role role=roleService.findRoleByType(roleType);
        roles.add(role);
        user.setRoles(roles);
    }

    @Override
    public UserResponse findById(Long id){
        Users user=userRepo.findById(id).orElseThrow(
                ()->new ApiException(ApiResponseCode.USER_NOT_FOUND, "user not found for :"+id)
        );
        return userMapper.toResponse(user);
    }

    @Override
    public Users findUserById(Long id){
        return userRepo.findById(id).orElseThrow(
                ()->new ApiException(ApiResponseCode.USER_NOT_FOUND, "user not found for :"+id)
        );
    }

    @Override
    public Users findByEmailOrMobile(String email, String mobile){
        return userRepo.findByEmailOrMobile(email,mobile)
                .orElseThrow(()->new ApiException(ApiResponseCode.USER_NOT_FOUND,"Invalid user Id/user id doesn't exist"));
    }



}
