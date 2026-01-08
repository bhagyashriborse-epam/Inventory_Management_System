package com.inventory.service;

import com.inventory.model.Product;
import com.inventory.persistence.ProductPersistenceService;
import com.inventory.validation.ProductValidator;

import java.util.List;
import java.util.Set;

public class InventoryManagementServiceImpl implements InventoryManagementService{

    private ProductPersistenceService ps;
    private ProductValidator vs;

    public InventoryManagementServiceImpl(ProductPersistenceService ps, ProductValidator vs) {
        this.ps = ps;
        this.vs = vs;
    }

    @Override
    public boolean addProduct(Product p) {
//        System.out.println("Service received product : " +p);
//        boolean isValid = vs.validate(p);
//        System.out.println("Validation result : "+isValid);
//
//        if(isValid) {
//            boolean saved = ps.saveProduct(p);
//            System.out.println("Saved to persistence : " + saved);
//            return saved;
//        }
//        return false;
        if(vs.validate(p)) {
            return ps.saveProduct(p);
        }
        return false;
    }

    @Override
    public boolean deleteProduct(String productId) {
        return ps.deleteProduct(productId);
    }

    @Override
    public boolean updateProduct(Product p) {
        if(vs.validate(p)) {
            return ps.updateProduct(p);
        }
        return false;
    }

    @Override
    public Product searchProduct(String productId) {
        return ps.getProduct(productId);
    }

    @Override
    public List<Product> listProducts() {
        return ps.getAllProducts();
    }

    @Override
    public Set<String> listCategories() {
        return ps.getAllCategories();
    }
}
