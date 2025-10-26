package ru.kuznetsova.SpringProject.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import ru.kuznetsova.SpringProject.repository.ProductRepository;

@Component
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public void saveProduct(String product) {
        productRepository.saveProduct(product);
    }
}

