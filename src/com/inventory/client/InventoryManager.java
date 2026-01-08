package com.inventory.client;

import com.inventory.model.Product;
import com.inventory.persistence.InmemoryPersistenceService;
import com.inventory.persistence.ProductPersistenceService;
import com.inventory.service.InventoryManagementService;
import com.inventory.service.InventoryManagementServiceImpl;
import com.inventory.validation.ProductValidator;
import com.inventory.validation.ProductValidatorImpl;

import java.util.Scanner;

public class InventoryManager {
    public static void main(String args[]) {
        ProductPersistenceService ps = new InmemoryPersistenceService();

        ProductValidator vs = new ProductValidatorImpl();

        InventoryManagementService service = new InventoryManagementServiceImpl(ps,vs);

        Scanner sc = new Scanner(System.in);

        while(true) {
            System.out.println();
            System.out.println("***** Inventory Menu *****");
            System.out.println("1. Add Product");
            System.out.println("2. Update Product");
            System.out.println("3. Delete Product");
            System.out.println("4. Search Product");
            System.out.println("5. List all Products");
            System.out.println("6. List Categories");
            System.out.println("0. Exit");

            System.out.println();
            System.out.println("Enter choice : ");
            int choice = sc.nextInt();

            switch(choice) {
                case 1 -> {
                    System.out.println("Id : ");
                    String id = sc.next();
                    System.out.println("Name : ");
                    String name = sc.next();
                    System.out.println("Category : ");
                    String cat = sc.next();
                    System.out.println("Price : ");
                    double price = sc.nextDouble();
                    System.out.println("Quantity : ");
                    int qty = sc.nextInt();

                    System.out.println(service.addProduct(new Product(id, name, cat, price, qty)));
                }

                case 2 -> {
                    System.out.println("Id : ");
                    String id = sc.next();

                    Product p = service.searchProduct(id);

                    if(p == null) {
                        System.out.println("Product not found...");
                        break;
                    }

                    System.out.println("New Quantity : ");
                    int qty = sc.nextInt();
                    sc.nextLine();

                    p.setQuantity(qty);
                    boolean updated = service.updateProduct(p);

                    if(updated) {
                        System.out.println("Product updated successfully");
                    } else {
                        System.out.println("Update failed");
                    }

                }

                case 3 -> {
                    System.out.println("Id : ");
                    System.out.println(service.deleteProduct(sc.next()));
                }

                case 4 -> {
                    System.out.println("Id : ");
                    System.out.println(service.searchProduct(sc.next()));
                }

                case 5 -> {
                    service.listProducts().forEach(System.out::println);
                }

                case 6 -> {
                    service.listCategories().forEach(System.out::println);
                }

                case 0 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid Choice");
            }
        }

//        service.addProduct(new Product("P1", "Laptop", "Electronics", 70000, 5));
//        service.addProduct(new Product("P2", "Mouse", "Electronics", 1000, 3));
//        service.addProduct(new Product("P3", "Chair", "Furniture", 3000, 10));
//        service.addProduct(new Product("P1", "table", "Furniture", 2000, 20));

//        System.out.println("Products : ");
//        service.listProducts().forEach(System.out::println);

//        System.out.println();
//        System.out.println("Unique Categories : ");
//        service.listCategories().forEach(System.out::println);

//        System.out.println();


    }
}
