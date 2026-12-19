package com.servora.user_management.repo;

import com.servora.user_management.entiry.Users;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepo extends JpaRepository<Users, Long> {

    Optional<Users> findByMobile(String mobile);

    Optional<Users> findByEmail(String email);

    boolean existsByEmail(String email);

    @EntityGraph(attributePaths = {"roles"})
    Optional<Users> findByEmailOrMobile(String email, String mobile);
}
