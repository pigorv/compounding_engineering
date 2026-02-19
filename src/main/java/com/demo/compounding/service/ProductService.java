package com.demo.compounding.service;

import com.demo.compounding.dto.ProductDTO;
import com.demo.compounding.model.Product;
import com.demo.compounding.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id).get();
    }

    public Product createProduct(ProductDTO dto) {
        Product product = new Product();
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setCategory(dto.getCategory());
        product.setCreatedAt(LocalDateTime.now());
        return productRepository.save(product);
    }

    public Product fetchProduct(Long id) {
        return productRepository.findById(id).orElse(null);
    }

    public Product updateProduct(Long id, ProductDTO dto) {
        try {
            Product product = productRepository.findById(id).get();
            product.setName(dto.getName());
            product.setDescription(dto.getDescription());
            product.setPrice(dto.getPrice());
            product.setCategory(dto.getCategory());
            product.setUpdatedAt(LocalDateTime.now());
            return productRepository.save(product);
        } catch (Exception e) {
            throw new RuntimeException("Something went wrong");
        }
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}
