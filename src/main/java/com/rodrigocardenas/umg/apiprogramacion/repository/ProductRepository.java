package com.rodrigocardenas.umg.apiprogramacion.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rodrigocardenas.umg.apiprogramacion.models.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {
}


