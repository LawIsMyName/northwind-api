package com.pluralsight.northwindapi.repository;

import com.pluralsight.northwindapi.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public class ProductRepository extends JpaRepository<Product, Integer> {

}
