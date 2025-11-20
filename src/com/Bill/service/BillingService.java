package com.Bill.service;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

import com.Bill.model.Bill;
import com.Bill.model.Customer;
import com.Bill.util.DBConnection;

public class BillingService {

    public static void generateBill(Customer customer, int units) {
        Bill bill = new Bill(customer, units); // internally calculates amount and date

        String sql = "INSERT INTO bills (meter_number, units, amount, bill_date) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.giveconnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, customer.getMeterNumber());
            pst.setInt(2, bill.getUnits());
            pst.setDouble(3, bill.getAmount());
            pst.setDate(4, Date.valueOf(bill.getDate()));

            int rows = pst.executeUpdate();
            if (rows > 0) {
                bill.displayBill();
            } else {
                System.out.println("Bill generation failed.");
            }

        } catch (SQLException e) {
            System.out.println("Error generating bill.");
            e.printStackTrace();
        }
    }

    public static void showAllBills() {
        String sql = "SELECT b.*, c.name, c.address, c.phone, c.password FROM bills b JOIN customers c ON b.meter_number = c.meter_number";

        try (Connection con = DBConnection.giveconnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            if (!rs.isBeforeFirst()) {
                System.out.println("No bills found.");
                return;
            }

            while (rs.next()) {
                Customer c = new Customer(
                        rs.getString("name"),
                        rs.getString("meter_number"),
                        rs.getString("address"),
                        rs.getString("phone"),
                        "****"      //password not visible to everyone         
                        );

                Bill bill = new Bill(c,
                        rs.getInt("units"),
                        rs.getDouble("amount"),
                        rs.getDate("bill_date").toLocalDate()
                );

                bill.displayBill();
                System.out.println("----------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Error fetching bills.");
            e.printStackTrace();
        }
    }
    public static void showBillsByMeter(String meterNumber) {
        String sql = "SELECT b.*, c.name, c.address, c.phone FROM bills b JOIN customers c ON b.meter_number = c.meter_number WHERE b.meter_number = ?";

        try (Connection con = DBConnection.giveconnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, meterNumber);
            ResultSet rs = pst.executeQuery();

            boolean found = false;
            while (rs.next()) {
                found = true;
                Customer c = new Customer(
                        rs.getString("name"),
                        rs.getString("meter_number"),
                        rs.getString("address"),
                        rs.getString("phone"),
                        "****"
                );

                Bill bill = new Bill(
                        c,
                        rs.getInt("units"),
                        rs.getDouble("amount"),
                        rs.getDate("bill_date").toLocalDate()
                );

                bill.displayBill();
                System.out.println("----------------------");
            }

            if (!found) {
                System.out.println("No bills found for meter number: " + meterNumber);
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving bills.");
            e.printStackTrace();
        }
    }
    public static void showBillHistory(String meterNumber) {
        String sql = "SELECT bill_date, units, amount FROM bills WHERE meter_number = ? ORDER BY bill_date DESC";

        try (Connection con = DBConnection.giveconnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, meterNumber);
            ResultSet rs = pst.executeQuery();

            boolean found = false;
            System.out.println("----- Bill History -----");
            while (rs.next()) {
                found = true;
                System.out.println("Date: " + rs.getDate("bill_date"));
                System.out.println("Units: " + rs.getInt("units"));
                System.out.println("Amount: ₹" + rs.getDouble("amount"));
                System.out.println("--------------------");
            }

            if (!found) {
                System.out.println("No history found.");
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving bill history.");
            e.printStackTrace();
        }
    }
    
    public static void filterBillsByMonth(String meterNumber) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Month (1-12): ");
        int month = sc.nextInt();
        System.out.print("Enter Year (e.g., 2025): ");
        int year = sc.nextInt();

        String sql = "SELECT * FROM bills WHERE meter_number = ? AND MONTH(bill_date) = ? AND YEAR(bill_date) = ?";

        try (Connection con = DBConnection.giveconnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, meterNumber);
            pst.setInt(2, month);
            pst.setInt(3, year);
            ResultSet rs = pst.executeQuery();

            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.println("Date   : " + rs.getDate("bill_date"));
                System.out.println("Units  : " + rs.getInt("units"));
                System.out.println("Amount : ₹" + rs.getDouble("amount"));
                System.out.println("--------------------");
            }

            if (!found) {
                System.out.println("No bills found for " + month + "/" + year);
            }

        } catch (SQLException e) {
            System.out.println("Error filtering bills.");
            e.printStackTrace();
        }
    }
    
    public static void viewMonthlyBillHistory() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Month (1–12): ");
        int month = sc.nextInt();
        System.out.print("Enter Year (e.g., 2025): ");
        int year = sc.nextInt();

        String sql = "SELECT b.*, c.name, c.address, c.phone " +
                     "FROM bills b JOIN customers c ON b.meter_number = c.meter_number " +
                     "WHERE MONTH(bill_date) = ? AND YEAR(bill_date) = ?";

        try (Connection con = DBConnection.giveconnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, month);
            pst.setInt(2, year);

            ResultSet rs = pst.executeQuery();
            boolean found = false;

            while (rs.next()) {
                found = true;

                Customer c = new Customer(
                        rs.getString("name"),
                        rs.getString("meter_number"),
                        rs.getString("address"),
                        rs.getString("phone"),
                        "****" // hide password
                );

                Bill bill = new Bill(
                        c,
                        rs.getInt("units"),
                        rs.getDouble("amount"),
                        rs.getDate("bill_date").toLocalDate()
                );

                bill.displayBill();
                System.out.println("-----------------------------");
            }

            if (!found) {
                System.out.println("No bills found for " + month + "/" + year);
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving monthly bill history.");
            e.printStackTrace();
        }
    }

}