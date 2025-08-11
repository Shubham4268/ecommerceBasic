package com.practice.ecommerce.config;

import com.practice.ecommerce.entity.Category;
import com.practice.ecommerce.entity.Product;
import com.practice.ecommerce.entity.User;
import com.practice.ecommerce.repository.CategoryRepository;
import com.practice.ecommerce.repository.ProductRepository;
import com.practice.ecommerce.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.apache.logging.log4j.ThreadContext.isEmpty;

@Component
public class DataSeeder implements CommandLineRunner {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public DataSeeder(ProductRepository productRepository, CategoryRepository categoryRepository, UserRepository userRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
        this.userRepository = userRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        Optional<User> admin = userRepository.findByUsername("shubham");
        if (admin.isEmpty()){
            User user = new User();
            user.setUsername("shubham");
            user.setPassword(passwordEncoder.encode("123"));
            user.setRole("ADMIN");

            userRepository.save(user);
            System.out.println("New admin added");
        }
        else {
            System.out.println("Admin fetched");
        }

//        productRepository.deleteAll();
//        categoryRepository.deleteAll();
//
////      Categories
//        Category electronics = new Category();
//        electronics.setName("Electronics");
//
//        Category clothing = new Category();
//        clothing.setName("Clothing");
//
//        Category home = new Category();
//        home.setName("Home and Kitchen");
//
//        List<Category> categories = categoryRepository.saveAll(Arrays.asList(electronics, clothing, home));
//
//
////        Products
//        Product phone = new Product();
//        phone.setName("Smartphone");
//        phone.setDescription("Latest Model Smartphone with amazing features");
//        phone.setImageUrl("https://placehold.co/600x400");
//        phone.setPrice(699.99);
//        phone.setCategory(categories.get(0));
//
//        Product laptop = new Product();
//        laptop.setName("Laptop");
//        laptop.setDescription("High performance laptop for work and play");
//        laptop.setImageUrl("https://placehold.co/600x400");;
//        laptop.setPrice(999.99);
//        laptop.setCategory(electronics);
//
//        Product jacket = new Product();
//        jacket.setName("Winter Jacket");
//        jacket.setDescription("Warm and cozy jacket for winter");
//        jacket.setImageUrl("https://placehold.co/600x400");;
//        jacket.setPrice(99.99);
//        jacket.setCategory(categories.get(1));
//
//        Product blender = new Product();
//        blender.setName("Blender");
//        blender.setDescription("High-speed blender for smoothies and soups");
//        blender.setImageUrl("https://placehold.co/600x400");;
//        blender.setPrice(49.99);
//        blender.setCategory(categories.get(2));
//
//        productRepository.saveAll(Arrays.asList(phone, laptop, jacket, blender));


    }



}