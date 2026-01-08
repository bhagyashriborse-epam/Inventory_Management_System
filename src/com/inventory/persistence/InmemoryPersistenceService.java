package com.inventory.persistence;

import com.inventory.model.Product;

import java.util.*;

public class InmemoryPersistenceService implements ProductPersistenceService{
    private Map<String, Product>  productMap = new HashMap<>();
    private Set<String> categorySet = new HashSet<>();

    public boolean saveProduct(Product p) {
        if(productMap.containsKey(p.getProductId())) {
            System.out.println("Product Id already exist");
            return false;
        }
        productMap.put(p.getProductId(),p);
        categorySet.add(p.getCategory());
        return true;
    }

    public boolean updateProduct(Product p) {
        if(!productMap.containsKey(p.getProductId())) {
            System.out.println("Product does not exist");
            return false;
        }
        productMap.put(p.getProductId(),p);
        categorySet.add(p.getCategory());
        return true;
    }

    public boolean deleteProduct(String productId) {
        Product removed = productMap.remove(productId);

        if(removed != null) {
            refreshCategories();
            return true;
        }
        return false;
    }

    private void refreshCategories() {
        categorySet.clear();
        for(Product p : productMap.values()) {
            categorySet.add(p.getCategory());
        }
    }

    public Product getProduct(String productId) {
        return productMap.get(productId);
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(productMap.values());
    }

    public Set<String> getAllCategories() {
        return categorySet;
    }

}
