package com.servora.user_management.repo;

import com.servora.core_service.enums.RoleType;
import com.servora.user_management.entiry.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RoleRepo extends JpaRepository<Role,Long> {

    Optional<Role> findByRole(RoleType role);

    List<Role> role(RoleType role);
}
