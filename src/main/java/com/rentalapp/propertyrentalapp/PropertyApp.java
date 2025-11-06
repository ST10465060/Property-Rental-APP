/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.rentalapp.propertyrentalapp;

import java.util.Scanner;

public class PropertyApp {
    
    public static void main(String[] args) {
        
        //Single Scanner for console input
        Scanner sc = new Scanner(System.in);
        Property property = new Property();
        
        //The start up prompt
        System.out.println("PROPERTY RENTALS - 2025");
        System.out.println("************************");
        System.out.print("Enter (1) to launch menu or any other key to exit: ");
        String start = sc.nextLine().trim();

        if (!start.equals("1")) {
            property.ExitPropertyApplication();
            sc.close();
            
            return;
        }

        boolean running = true;
        
        //Menu loop with Switch
        while (running) {
            printMenu();
            System.out.print("Enter option number: ");
            String choice = sc.nextLine().trim();

            switch (choice) { case "1": property.EnterProperty(sc);
                    break;
                
            case "2": property.SearchProperty(sc);
                    break;
                
            case "3": property.UpdateProperty(sc);
                    break;
                
            case "4": property.DeleteProperty(sc);
                    break;
                
            case "5": property.PropertyRentalReport();
                    break;
                
            case "6": property.ExitPropertyApplication();
                    
            running = false;
                    
                    continue;
                
            default: System.out.println("Invalid option. Please try again.");
            }

            //Return to menu prompt
            System.out.print("Enter (1) to launch menu or any other key to exit: ");
            String again = sc.nextLine().trim();
            
            if (!again.equals("1")) {
                property.ExitPropertyApplication();
                running = false;
            }
        }

        sc.close();
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("Please select one of the following menu items:");
        System.out.println("(1) Enter new property.");
        System.out.println("(2) Search for property.");
        System.out.println("(3) Update property");
        System.out.println("(4) Delete a property.");
        System.out.println("(5) Print property report - 2025");
        System.out.println("(6) Exit Application.");
    }
}
