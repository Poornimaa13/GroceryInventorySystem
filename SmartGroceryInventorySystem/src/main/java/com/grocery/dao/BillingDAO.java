package com.grocery.dao;

import com.grocery.config.DBConnection;
import com.grocery.model.BillItem;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BillingDAO {

    public int createBill(double totalAmount) {

        int billId = 0;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO bills(total_amount) VALUES(?)";

            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            ps.setDouble(1, totalAmount);

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next()) {
                billId = rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return billId;
    }

    public void addBillItem(BillItem item) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO bill_items(bill_id,product_id,quantity,price) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, item.getBillId());
            ps.setInt(2, item.getProductId());
            ps.setInt(3, item.getQuantity());
            ps.setDouble(4, item.getPrice());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<BillItem> getBillItems(int billId) {

        List<BillItem> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM bill_items WHERE bill_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, billId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                BillItem item = new BillItem();

                item.setItemId(rs.getInt("item_id"));
                item.setBillId(rs.getInt("bill_id"));
                item.setProductId(rs.getInt("product_id"));
                item.setQuantity(rs.getInt("quantity"));
                item.setPrice(rs.getDouble("price"));

                list.add(item);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}