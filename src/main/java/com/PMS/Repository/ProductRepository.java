package com.PMS.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.PMS.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {
List<Product> findByManufacture(String manufacture);


}
