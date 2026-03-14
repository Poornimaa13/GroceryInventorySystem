package com.grocery.util;

import java.io.FileWriter;

public class InvoiceGenerator {

    public static void generateInvoice(String content) {

        try {

            FileWriter fw = new FileWriter("invoice.txt");

            fw.write(content);

            fw.close();

            System.out.println("Invoice saved");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}