package com.example.demo.repositories;

import com.example.demo.models.RoleEntity;
import com.example.demo.models.TokenEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IRoleRepository extends JpaRepository<RoleEntity, Long> {
}
