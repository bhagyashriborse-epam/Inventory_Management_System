package com.inventory.validation;

import com.inventory.model.Product;

public class ProductValidatorImpl implements ProductValidator{
    @Override
    public boolean validate(Product p) {
//        System.out.println("Validator called");
        if(p == null) return false;
        if(p.getProductId() == null || p.getProductId().trim().isEmpty()) return false;
        if(p.getName()==null || p.getName().trim().isEmpty()) return false;
        if(p.getCategory()==null || p.getCategory().trim().isEmpty()) return false;
        if(p.getPrice() <=0) return false;
        if(p.getQuantity() < 0) return false;

        return true;
    }
}
