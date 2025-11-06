/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.rentalapp.propertyrentalapp;

import java.util.ArrayList;
import java.util.Scanner;

public class Property {
   
    //In-memory collection 
    private final ArrayList<PropertyModel> properties = new ArrayList<>();

    //Enter a new property
    public void EnterProperty(Scanner sc) {
        System.out.println();
        System.out.println("ENTER A NEW PROPERTY FOR RENTAL");
        System.out.println("****");

        System.out.print("Enter the property id: ");
        String id = sc.nextLine().trim();

        System.out.print("Enter the property address: ");
        String address = sc.nextLine().trim();

        double amount = promptRentalAmount(sc);

        System.out.print("Enter the property agent: ");
        String agent = sc.nextLine().trim();

        PropertyModel p = new PropertyModel(id, address, amount, agent);
        properties.add(p);

        System.out.println("New property processed successfully!");
    }

    //Search for a property
    public void SearchProperty(Scanner sc) {
        System.out.print("Enter the property id to search: ");
        String id = sc.nextLine().trim();
        System.out.println("----------------------------------------");
        int idx = findIndexById(id);
        if (idx >= 0) {
            printProperty(properties.get(idx));
        } else {
            System.out.println("Rental property with property Id: " + id + " was not found!");
        }
        System.out.println("----------------------------------------");
    }

    //Update property
    public void UpdateProperty(Scanner sc) {
        System.out.print("Enter the property id to update: ");
        String id = sc.nextLine().trim();
        int idx = findIndexById(id);
        if (idx < 0) {
            System.out.println("Rental property with property Id: " + id + " was not found!");
            return;
        }
        PropertyModel p = properties.get(idx);

        System.out.print("Enter the property address: ");
        String address = sc.nextLine().trim();

        double amount = promptRentalAmount(sc);

        System.out.print("Enter the property agent: ");
        String agent = sc.nextLine().trim();

        p.PropertyAddress = address;
        p.PropertyRentalAmount = amount;
        p.AgentName = agent;

        System.out.println("Property updated successfully!");
    }

    //Delete property
    public void DeleteProperty(Scanner sc) {
        System.out.print("Enter the property id to delete: ");
        String id = sc.nextLine().trim();
        int idx = findIndexById(id);
        if (idx < 0) {
            System.out.println("Rental property with property Id: " + id + " was not found!");
            return;
        }
        System.out.print("Are you sure you want to delete property " + id + "? (Y/N): ");
        String confirm = sc.nextLine().trim();
        if (confirm.equalsIgnoreCase("Y")) {
            properties.remove(idx);
            System.out.println("Property with Property Id: " + id + " WAS deleted!");
        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    //Amount validation method (used in testing)
    public boolean PropertyAmountValidation(double amount) {
        return amount >= 1500.0;
    }

    //Report
    public void PropertyRentalReport() {
        System.out.println();
        System.out.println("+--------------------------------------+");
        System.out.println("|       PROPERTY RENTAL REPORT - 2025  |");
        System.out.println("+--------------------------------------+");
        if (properties.isEmpty()) {
            System.out.println("| No properties captured yet.          |");
        } else {
            for (PropertyModel p : properties) {
                System.out.println("PROPERTY ID: " + p.PropertyId);
                System.out.println("PROPERTY ADDRESS: " + p.PropertyAddress);
                System.out.println("PROPERTY RENTAL AMOUNT: R" + p.PropertyRentalAmount);
                System.out.println("PROPERTY AGENT: " + p.AgentName);
                System.out.println("----------------------------------------");
            }
        }
    }

    //Exit
    public void ExitPropertyApplication() {
        System.out.println("Exiting application... Goodbye!");
    }

    //Helper methods
    private int findIndexById(String id) {
        for (int i = 0; i < properties.size(); i++) {
            PropertyModel pm = properties.get(i);
            if (pm.PropertyId != null && pm.PropertyId.equalsIgnoreCase(id)) {
                return i;
            }
        }
        return -1;
    }

    
    
    //Loops until a numeric amount >= 1500 is entered
    private double promptRentalAmount(Scanner sc) {
        while (true) {
            System.out.print("Enter the property rental price per month: ");
            String input = sc.nextLine().trim();
            double value;
            try {
                value = Double.parseDouble(input);
            } catch (NumberFormatException ex) {
                System.out.print("You have entered an invalid amount! Please re-enter the property rental amount >> ");
                continue;
            }
            if (!PropertyAmountValidation(value)) {
                System.out.print("You have entered an invalid amount! Please re-enter the property rental amount >> ");
                continue;
            }
            return value;
        }
    }

    private void printProperty(PropertyModel p) {
        System.out.println("PROPERTY ID: " + p.PropertyId);
        System.out.println("PROPERTY ADDRESS: " + p.PropertyAddress);
        System.out.println("PROPERTY RENTAL AMOUNT: R" + p.PropertyRentalAmount);
        System.out.println("PROPERTY AGENT: " + p.AgentName);
    }

//Add a property directly (used by tests)
public void addProperty(PropertyModel p) {
    if (p != null) {
        properties.add(p);
    }
}

//Search by id, return the model or null
public PropertyModel searchPropertyById(String id) {
    int idx = findIndexById(id);
    if (idx >= 0) {
        return properties.get(idx);
    }
    return null;
}

//Update by id; returns true if updated, false if id not found
public boolean updatePropertyById(String id, String newAddress, double newAmount, String newAgent) {
    
    int idx = findIndexById(id);
   
    if (idx < 0) return false;
    
    if (!PropertyAmountValidation(newAmount)) return false; // keep validation consistent
    
    PropertyModel p = properties.get(idx); 
    p.PropertyAddress = newAddress;
    p.PropertyRentalAmount = newAmount;
    p.AgentName = newAgent;
    
    return true;
}

//Delete by id; returns true if deleted, false if not found
public boolean deletePropertyById(String id) {
    int idx = findIndexById(id);
    if (idx < 0) return false;
    properties.remove(idx);
    return true;
  }

}

