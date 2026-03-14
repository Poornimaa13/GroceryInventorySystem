package com.grocery.service;

import com.grocery.dao.ProductDAO;
import com.grocery.model.Product;

import java.util.List;

public class InventoryService {

    ProductDAO dao = new ProductDAO();

    public void addProduct(String name,double price,int qty,int lowStock){

        Product p = new Product(name,price,qty,lowStock);

        dao.addProduct(p);
    }

    public void showProducts(){

        List<Product> list = dao.getAllProducts();

        for(Product p : list){

            System.out.println(p.getProductId()+" "
                    +p.getName()+" "
                    +p.getPrice()+" "
                    +p.getQuantity());
        }
    }
}