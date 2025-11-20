package com.Bill.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import com.Bill.model.Customer;
import com.Bill.util.DBConnection;

public class CustomerService {

    public static void addCustomer(Customer customer) {
        String sql = "INSERT INTO customers (meter_number, name, address, phone,password) VALUES (?, ?, ?, ?,?)";
        try (Connection con = DBConnection.giveconnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, customer.getMeterNumber());
            pst.setString(2, customer.getName());
            pst.setString(3, customer.getAddress());
            pst.setString(4, customer.getPhone());
            pst.setString(5, customer.getPassword());

            int rows = pst.executeUpdate();
            if (rows > 0) {
                System.out.println("Customer added successfully.");
            } else {
                System.out.println("Customer not added.");
            }
        } catch (SQLException e) {
            System.out.println("Error adding customer.");
            e.printStackTrace();
        }
    }

    public static Customer findCustomer(String meterNumber) {
        String sql = "SELECT * FROM customers WHERE meter_number = ?";
        try (Connection con = DBConnection.giveconnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, meterNumber);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                return new Customer(
                    rs.getString("name"),
                    rs.getString("meter_number"),
                    rs.getString("address"),
                    rs.getString("phone"),
                    rs.getString("password"));
            }

        } catch (SQLException e) {
            System.out.println("Error fetching customer.");
            e.printStackTrace();
        }
        return null;
    }

    public static ArrayList<Customer> getAllCustomers() {
        ArrayList<Customer> list = new ArrayList<>();
        String sql = "SELECT * FROM customers";

        try (Connection con = DBConnection.giveconnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Customer(
                        rs.getString("name"),
                        rs.getString("meter_number"),
                        rs.getString("address"),
                        rs.getString("phone"),
                        rs.getString("password")
                ));
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving customers.");
            e.printStackTrace();
        }
        return list;
    }
    public static boolean login(String meterNumber, String password) {
        String sql = "SELECT * FROM customers WHERE meter_number = ? AND password = ?";

        try (Connection con = DBConnection.giveconnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, meterNumber);
            pst.setString(2, password);
            ResultSet rs = pst.executeQuery();
            return rs.next();

        } catch (SQLException e) {
            System.out.println("Error during customer login.");
            e.printStackTrace();
            return false;
        }
    }
    public static void updateCustomer(Customer customer) {
        String sql = "UPDATE customers SET name=?, address=?, phone=?, password=? WHERE meter_number=?";

        try (Connection con = DBConnection.giveconnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, customer.getName());
            pst.setString(2, customer.getAddress());
            pst.setString(3, customer.getPhone());
            pst.setString(4, customer.getPassword());
            pst.setString(5, customer.getMeterNumber());

            int rows = pst.executeUpdate();
            if (rows > 0) {
                System.out.println("Customer updated successfully.");
            } else {
                System.out.println("Update failed.");
            }

        } catch (SQLException e) {
            System.out.println("Error during update.");
            e.printStackTrace();
        }
    }
    
    public static boolean deleteCustomer(String meterNumber) {
        String sql = "DELETE FROM customers WHERE meter_number=?";

        try (Connection con = DBConnection.giveconnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, meterNumber);
            int rows = pst.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("Error during deletion.");
            e.printStackTrace();
            return false;
        }
    }
}