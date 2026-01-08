package com.inventory.service;

import com.inventory.model.Product;

import java.util.List;
import java.util.Set;

public interface InventoryManagementService {
    boolean addProduct(Product p);
    boolean deleteProduct(String productId);
    boolean updateProduct(Product p);
    Product searchProduct(String productId);
    List<Product> listProducts();
    Set<String> listCategories();
}
