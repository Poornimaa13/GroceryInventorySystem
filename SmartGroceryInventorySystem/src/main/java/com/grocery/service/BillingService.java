package com.grocery.service;

import com.grocery.dao.BillingDAO;
import com.grocery.dao.ProductDAO;
import com.grocery.model.BillItem;
import com.grocery.model.Product;

import java.util.List;
import java.util.Scanner;

public class BillingService {

    ProductDAO productDAO = new ProductDAO();
    BillingDAO billingDAO = new BillingDAO();

    public void createBill() {

        Scanner sc = new Scanner(System.in);

        double total = 0;

        int billId = billingDAO.createBill(0);

        while (true) {

            System.out.println("Enter Product ID (0 to finish):");
            int id = sc.nextInt();

            if (id == 0)
                break;

            System.out.println("Enter Quantity:");
            int qty = sc.nextInt();

            List<Product> products = productDAO.getAllProducts();

            for (Product p : products) {

                if (p.getProductId() == id) {

                    double price = p.getPrice() * qty;

                    total += price;

                    BillItem item = new BillItem(billId, id, qty, price);

                    billingDAO.addBillItem(item);

                    productDAO.updateStock(id, qty);

                    System.out.println(p.getName() + " added to bill");
                }
            }
        }

        System.out.println("Total Bill Amount: " + total);
    }
}