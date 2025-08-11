package com.practice.ecommerce.controller;

import com.practice.ecommerce.entity.Category;
import com.practice.ecommerce.service.CategoryServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Scanner;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    @Autowired
    private CategoryServices categoryServices;

    @GetMapping
    public List<Category> getAllCategories(){
        return categoryServices.findAllCategories();
    }

}