package com.practice.ecommerce.repository;

import com.practice.ecommerce.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Scanner;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

}