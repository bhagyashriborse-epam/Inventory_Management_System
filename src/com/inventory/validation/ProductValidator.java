package com.inventory.validation;

import com.inventory.model.Product;

public interface ProductValidator {
    boolean validate(Product p);
}
