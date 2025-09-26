package com.demo.ecommerce.config;


import com.demo.ecommerce.model.Product;
import com.demo.ecommerce.model.User;
import com.demo.ecommerce.repository.ProductRepository;
import com.demo.ecommerce.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired private UserRepository userRepository;
    @Autowired private ProductRepository productRepository;
    @Autowired private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.findByEmail("user@test.com").isEmpty()) {
            User user = new User();
            user.setEmail("user@test.com");
            user.setPassword(passwordEncoder.encode("password"));
            user.setName("Test User");
            user.setRole("USER");
            userRepository.save(user);
        }

        if (productRepository.count() == 0) {
            Product p1 = new Product();
            p1.setName("iPhone 15");
            p1.setDescription("сифон");
            p1.setPrice(new BigDecimal("1337"));
            p1.setStock(50);
            productRepository.save(p1);

            Product p2 = new Product();
            p2.setName("Samsung Galaxy S24");
            p2.setDescription("ведроид");
            p2.setPrice(new BigDecimal("228"));
            p2.setStock(30);
            productRepository.save(p2);

            Product p3 = new Product();
            p3.setName("MacBook Pro");
            p3.setDescription("шмакбук");
            p3.setPrice(new BigDecimal("666"));
            p3.setStock(20);
            productRepository.save(p3);
        }
    }
}
