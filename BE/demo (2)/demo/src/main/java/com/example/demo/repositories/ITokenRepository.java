package com.example.demo.repositories;

import com.example.demo.models.TokenEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ITokenRepository extends JpaRepository<TokenEntity, Long> {
}
