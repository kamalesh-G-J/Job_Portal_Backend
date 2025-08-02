package com.example.JobPortal.Repository;

import com.example.JobPortal.model.Roles;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Roles,Integer> {
    Optional<Roles> findByRoleName(java.lang.String roleName);
}
