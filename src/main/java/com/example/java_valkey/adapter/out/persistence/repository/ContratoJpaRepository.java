package com.example.java_valkey.adapter.out.persistence.repository;

import com.example.java_valkey.adapter.out.persistence.entity.ContratoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContratoJpaRepository extends JpaRepository<ContratoEntity, String> {
}
