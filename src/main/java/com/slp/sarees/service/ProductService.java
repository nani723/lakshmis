package com.slp.sarees.service;

import com.slp.sarees.model.Category;
import com.slp.sarees.model.Product;
import com.slp.sarees.repository.CategoryRepository;
import com.slp.sarees.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public List<Product> getAllProducts() {
        log.debug("Fetching all products");
        return productRepository.findAll();
    }

    public List<Product> getProductsByCategory(Long categoryId) {
        log.debug("Fetching products for category id: {}", categoryId);
        return productRepository.findByCategoryId(categoryId);
    }

    public List<Product> searchProducts(String query) {
        log.debug("Searching products for query: {}", query);
        return productRepository.findByNameContainingIgnoreCase(query);
    }

    public Product saveProduct(Product product) {
        log.info("Saving product: {}", product.getName());
        return productRepository.save(product);
    }
}
