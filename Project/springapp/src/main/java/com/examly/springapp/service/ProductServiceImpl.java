package com.examly.springapp.service;

import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {
    
    private final ProductRepo productRepo;
    
    public ProductServiceImpl(ProductRepo productRepo) {
        this.productRepo = productRepo;
    }
    
    @Override
    public Product saveProduct(Product product) {
        if (product == null) {
            return null;
        }
        return productRepo.save(product);
    }
    
    @Override
    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }
    
    @Override
    public Product getProductById(Long id) {
        return productRepo.findById(id).orElse(null);
    }
    
    @Override
    public Product updateProduct(Long id, Product product) {
        product.setProductId(id);
        return productRepo.save(product);
    }
    
    @Override
    public void deleteProduct(Long id) {
        if (id != null) {
            productRepo.deleteById(id);
        }
    }
}