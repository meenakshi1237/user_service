package com.servora.user_management.entiry;

import com.servora.core_service.enums.RoleType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import java.util.Set;

@Entity
@Setter
@Getter
@Table(name = "role")
@SequenceGenerator(
        name = "role_seq_generator",
        sequenceName = "role_seq",
        allocationSize = 1
)
public class Role extends BaseEntity{

    @Enumerated(EnumType.STRING)
    private RoleType role;
    private String description;
    @ManyToMany(mappedBy = "roles")
    private Set<Users> users;

}
