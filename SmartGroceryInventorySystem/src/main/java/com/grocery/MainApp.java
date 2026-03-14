package com.grocery;

import com.grocery.service.BillingService;
import com.grocery.service.InventoryService;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        InventoryService inventory = new InventoryService();
        BillingService billing = new BillingService();

        while (true) {

            System.out.println("\nSMART GROCERY SYSTEM");

            System.out.println("1 Add Product");
            System.out.println("2 View Products");
            System.out.println("3 Generate Bill");
            System.out.println("4 Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("Enter Name");
                    String name = sc.next();

                    System.out.println("Enter Price");
                    double price = sc.nextDouble();

                    System.out.println("Enter Quantity");
                    int qty = sc.nextInt();

                    System.out.println("Enter Low Stock Level");
                    int low = sc.nextInt();

                    inventory.addProduct(name,price,qty,low);

                    break;

                case 2:

                    inventory.showProducts();

                    break;

                case 3:

                    billing.createBill();

                    break;

                case 4:

                    System.exit(0);
            }
        }
    }
}