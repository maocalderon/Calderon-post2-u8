package com.example.inventariocqrs.adapter.persistence;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProductoJpaRepository extends JpaRepository<ProductoJpaEntity, String> {}
