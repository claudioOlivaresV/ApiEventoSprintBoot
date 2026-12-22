package com.gestion.eventos.claudioOlivares.demo.repository;

import com.gestion.eventos.claudioOlivares.demo.api.domain.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role,Long> {
}
