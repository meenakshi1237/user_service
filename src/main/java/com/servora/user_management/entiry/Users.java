package com.servora.user_management.entiry;


import com.servora.core_service.enums.AccountStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Entity
@Getter
@Setter
@Table(name = "users")
@SequenceGenerator(
        name = "user_seq_generator",
        sequenceName = "users_seq",
        allocationSize = 1
)
public class Users extends BaseEntity {
    private String name;
    private String email;
    private String password;
    private String mobile;
    @Enumerated(EnumType.STRING)
    private AccountStatus status;
    @ManyToMany
    @JoinTable(
            name = "user_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<Role> roles;
}
