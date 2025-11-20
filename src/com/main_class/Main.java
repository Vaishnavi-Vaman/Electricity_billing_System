package com.main_class;
import java.util.Scanner;

import com.Bill.model.Customer;
import com.Bill.service.AdminService;
import com.Bill.service.BillingService;
import com.Bill.service.CustomerService;
public class Main {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== Electricity Billing System =====");
            System.out.println("1. Admin Login");
            System.out.println("2. Customer Login");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    if (AdminService.login()) {
                        adminMenu();
                    } else {
                        System.out.println("Invalid Admin credentials.");
                    }
                    break;

                case 2:
                    System.out.print("Enter Meter Number: ");
                    String meter = sc.nextLine();
                    System.out.print("Enter Password: ");
                    String password = sc.nextLine();

                    if (CustomerService.login(meter, password)) {
                        customerMenu(meter);
                    } else {
                        System.out.println("Invalid Customer credentials.");
                    }
                    break;

                case 3:
                    System.out.println("Exiting... Thank you!");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
 // Admin menu
    public static void adminMenu() {
        int choice;
        do {
            System.out.println("\n--- Admin Panel ---");
            System.out.println("1. Add Customer");
            System.out.println("2. Generate Bill");
            System.out.println("3. View All Bills");
            System.out.println("4. Update Customer");
            System.out.println("5. Delete Customer");
            System.out.println("6. View Monthly Bill History");
            System.out.println("7. Logout");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: addCustomer(); break;
                case 2: generateBill(); break;
                case 3: BillingService.showAllBills(); break;
                case 4: updateCustomer(); break;
                case 5: deleteCustomer(); break;
                case 6: BillingService.viewMonthlyBillHistory(); break;
                case 7: System.out.println("Admin logged out."); break;
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 7);
    }

    // Customer menu
    public static void customerMenu(String meter) {
        int choice;
        do {
            System.out.println("\n--- Customer Panel ---");
            System.out.println("1. View My Bills");
            System.out.println("2. View My Bill History");
            System.out.println("3. Filter Bills by Month");
            System.out.println("4. Logout");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: BillingService.showBillsByMeter(meter); break;
                case 2: BillingService.showBillHistory(meter); break;
                case 3: BillingService.filterBillsByMonth(meter); break;
                case 4: System.out.println("Customer logged out."); break;
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 4);
    }

    public static void addCustomer() {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Meter Number: ");
        String meter = sc.nextLine();
        System.out.print("Enter Address: ");
        String address = sc.nextLine();
        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();
        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        Customer customer = new Customer(name, meter, address, phone, password);
        CustomerService.addCustomer(customer);

        
    }

    public static void generateBill() {
        System.out.print("Enter Meter Number: ");
        String meter = sc.nextLine();
        Customer customer = CustomerService.findCustomer(meter);
        if (customer == null) {
            System.out.println("Customer not found.");
            return;
        }

        System.out.print("Enter Units Consumed: ");
        int units = sc.nextInt();
        sc.nextLine(); // consume newline

        BillingService.generateBill(customer, units);
    }
    public static void updateCustomer() {
        System.out.print("Enter Meter Number of Customer to Update: ");
        String meter = sc.nextLine();
        Customer existing = CustomerService.findCustomer(meter);

        if (existing == null) {
            System.out.println("Customer not found.");
            return;
        }

        System.out.println("Leave field blank to keep existing value.");

        System.out.print("New Name (" + existing.getName() + "): ");
        String name = sc.nextLine();
        if (name.isEmpty()) name = existing.getName();

        System.out.print("New Address (" + existing.getAddress() + "): ");
        String address = sc.nextLine();
        if (address.isEmpty()) address = existing.getAddress();

        System.out.print("New Phone (" + existing.getPhone() + "): ");
        String phone = sc.nextLine();
        if (phone.isEmpty()) phone = existing.getPhone();

        System.out.print("New Password (****): ");
        String password = sc.nextLine();
        if (password.isEmpty()) password = existing.getPassword();

        Customer updated = new Customer(name, meter, address, phone, password);
        CustomerService.updateCustomer(updated);
    }
    
    public static void deleteCustomer() {
        System.out.print("Enter Meter Number of Customer to Delete: ");
        String meter = sc.nextLine();
        boolean deleted = CustomerService.deleteCustomer(meter);
        if (deleted) {
            System.out.println("Customer deleted successfully.");
        } else {
            System.out.println("Customer not found or deletion failed.");
        }
    }
}