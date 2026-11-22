package com.ledger.inventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ledger.inventory.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}