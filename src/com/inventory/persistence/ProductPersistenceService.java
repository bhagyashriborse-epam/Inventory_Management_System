package com.inventory.persistence;

import com.inventory.model.Product;

import java.util.List;
import java.util.Set;

public interface ProductPersistenceService {

    boolean saveProduct(Product p);
    boolean updateProduct(Product p);
    boolean deleteProduct(String productId);
    Product getProduct(String ProductId);
    List<Product> getAllProducts();
    Set<String> getAllCategories();

}
