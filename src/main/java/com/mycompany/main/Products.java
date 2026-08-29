/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author Sebola Kagiso 25056538
 */
import java.util.Scanner;

// Products class contains the methods used by the program
public class Products {

    // Create one Scanner called K to read user input
    static Scanner K = new Scanner(System.in);

    // Create an array that can store a maximum of 15 products
    static ReportData[] storeItems = new ReportData[15];

    // This method displays the main menu
    // It returns the option selected by the user
    public static int DisplayMenu() {

        // Display menu options
        System.out.println("Please select one of the following menu items:");
        System.out.println("(1) Capture a new product.");
        System.out.println("(2) Search for a product.");
        System.out.println("(3) Update a product.");
        System.out.println("(4) Delete a product.");
        System.out.println("(5) Print report.");
        System.out.println("(6) Exit Application.");

        // Variable used to store the user's menu choice
        int choice = 0;

        System.out.print("choice >> ");

        // Keep asking until the user enters a correct choice
        while (true) {

            // Read the number entered by the user
            choice = K.nextInt();

            // Clear the Enter key left by nextInt()
            K.nextLine();

            // Check if the choice is NOT between 1 and 6
            if (!(choice > 0 && choice < 7)) {

                System.out.print("Choice must be between 1 and 6");

                // Go back to the beginning of the loop
                continue;
            }

            System.out.println("");

            // Send the selected number back to the main class
            return choice;
        }
    }


    // This method captures a new product
    public static void CaptureProduct() {

        // Check whether the array is already full
        if (ReportData.index >= storeItems.length) {

            System.out.println("Maximum number of products has been reached");

            // Stop this method
            return;
        }

        else {

            System.out.println("CAPTURE A NEW PRODUCT");
            System.out.println("**************************");

            // Ask the user for the product code
            System.out.print("Enter the product code:");

            // Store the product code
            String prodCode = K.nextLine();


            // Search through products that are already stored
            for (int i = 0; i < ReportData.index; i++) {

                // Check if the product code already exists
                if (storeItems[i] != null &&
                    storeItems[i].getProductCode().equalsIgnoreCase(prodCode)) {

                    System.out.println( "Product " + storeItems[i].getProductName() + " is already in the system" );

                    // Stop because duplicate products should not be saved
                    return;
                }
            }


            // Ask for the product name
            System.out.print("Enter the product name:");

            // Store the product name
            String prodName = K.nextLine();


            // Display the available product categories
            System.out.println("");
            System.out.println("Select the product category:");
            System.out.println("Desktop Computer - 1");
            System.out.println("Laptop - 2");
            System.out.println("Tablet - 3");
            System.out.println("Printer - 4");
            System.out.println("Gaming Console - 5");

            System.out.print("Product category >> ");

            // Variable that stores the category number
            int category;


            // Keep asking until a valid category is entered
            while (true) {

                // Read the category number
                category = K.nextInt();

                // Clear the Enter key
                K.nextLine();

                // Check if category is outside 1 to 5
                if (category < 1 || category > 5) {

                    System.out.println( "Category must be between 1 and 5");

                    // Ask again
                    continue;
                }

                // Leave the loop if category is valid
                break;
            }


            System.out.println("");

            // Ask the user to choose a warranty
            System.out.print(  "Indicate the product warranty. "  + "Enter (1) for 6 months or any other key for 2 years. ");

            // Store the warranty choice
            String warranty = K.nextLine();

            // Store the number of warranty months
            double warrantyMonths;


            // If the user enters 1, warranty is 6 months
            if (warranty.trim().equals("1")) {

                warrantyMonths = 6.0;
            }

            // Any other key gives a 2-year warranty
            else {

                warrantyMonths = 24.0;
            }


            System.out.println("");

            // Ask for the product price
            System.out.print("Enter the price for " + prodName + " >> " );

            double price;

            // Keep asking until a valid price is entered
            while (true) {

                // Read the price
                price = K.nextDouble();

                // Clear the Enter key
                K.nextLine();

                // Price cannot be negative
                if (price < 0) {

                    System.out.println( "Price cannot be negative, Enter price again:");

                    continue;
                }

                // Leave loop if price is valid
                break;
            }


            // Variable for stock quantity
            int stock;


            // Keep asking until valid stock is entered
            while (true) {

                System.out.print( "Enter Stock level for "  + prodName  + " >> " );

                // Read stock level
                stock = K.nextInt();

                // Clear the Enter key
                K.nextLine();

                // Stock cannot be negative
                if (stock < 0) {

                    System.out.println( "Stock cannot be negative" );

                    continue;
                }

                break;
            }


            // Ask for the supplier
            System.out.print("Enter the supplier for " + prodName+ " >> " );

            // Store supplier name
            String supplier = K.nextLine();
            
            // Create a new ReportData object containing the product details
            ReportData i1 = new ReportData(
                prodCode.trim(),
                prodName.trim(),
                warrantyMonths,
                category,
                price,
                stock,
                supplier
            );


            // Send the new product to the SaveProduct method
            SaveProduct(i1);
        }
    }


    // This method saves a product into the array
    public static void SaveProduct(ReportData i1) {

        // Save the product at the current available position
        storeItems[ReportData.index] = i1;

        // Increase the number of stored products by 1
        ReportData.index++;

        System.out.println("Product details has been saved successfully!!!");
    }


    // This method searches for a product using its product code
    public static void SearchProduct() {

        // Ask the user for the product code
        System.out.print( "Please enter the product code to search: ");

        String prodCode = K.nextLine();


        // Search through all stored products
        for (int i = 0; i < ReportData.index; i++) {

            // Check if the product code matches
            if (storeItems[i] != null &&
                storeItems[i].getProductCode().equals(prodCode)) {

                // Display the product if found
                System.out.println("*************************************************");
                System.out.println("PRODUCT SEARCH RESULTS");
                System.out.println("*************************************************");

                System.out.println( "PRODUCT CODE: " + storeItems[i].getProductCode() );

                System.out.println( "PRODUCT NAME: " + storeItems[i].getProductName());

                System.out.println("PRODUCT WARRANTY: " + (storeItems[i].getWarranty() / 12) + " years");

                System.out.println( "PRODUCT CATEGORY: " + CategName(storeItems[i].getCategory()));

                System.out.println( "PRODUCT PRICE: R" + storeItems[i].getPrice() );

                System.out.println(  "PRODUCT STOCK LEVELS: " + storeItems[i].getstockLevels());

                System.out.println(  "PRODUCT SUPPLIER: " + storeItems[i].getSupplier() );

                // Stop searching because product was found
                return;
            }
        }


        // This only displays if no matching product was found
        System.out.println(  "The product cannot be located. Invalid Product");
    }


    // This method deletes a product
    public static void DeleteProduct() {

        // Ask for the product code
        System.out.print( "Please enter the product code to delete: ");

        String prodCode = K.nextLine();

        // Assume the product has not been found yet
        boolean found = false;


        // Search through the array
        for (int i = 0; i < ReportData.index; i++) {

            // Check whether the product code matches
            if (storeItems[i] != null &&
                storeItems[i].getProductCode().equals(prodCode)) {

                // Product has been found
                found = true;

                // Ask the user to confirm deletion
                System.out.println(  "Are you sure that you want to delete? " + "(y) for yes, any other key to cancel" );

                String confirm = K.nextLine();


                // Check if the user entered y
                if ("y".equalsIgnoreCase(confirm.trim())) {

                    // Move all products after the deleted product one place left
                    for (int j = i;
                         j < ReportData.index - 1;
                         j++) {

                        storeItems[j] = storeItems[j + 1];
                    }


                    // Clear the duplicated last position
                    storeItems[ReportData.index - 1] = null;

                    // Reduce the number of products by one
                    ReportData.index--;

                    System.out.println("Deletion was successful");

                    // Stop the loop
                    break;
                }

                else {

                    // User chose not to delete
                    System.out.println("Cancellation successful");
                }
            }
        }


        // If product was never found
        if (!found) {

            System.out.println( "The product was not found in the system" );
        }
    }


    // This method updates an existing product
    public static void UpdateProduct() {

        // Ask for the product code
        System.out.print("Please enter the product code to update: " );

        String prodCod = K.nextLine().trim();

        // Assume the product has not been found
        boolean code = false;


        // Search through stored products
        for (int i = 0; i < ReportData.index; i++) {

            // Check if product code matches
            if (storeItems[i] != null &&
                storeItems[i].getProductCode().equals(prodCod)) {

                // Product has been found
                code = true;


                // ---------------- WARRANTY UPDATE ----------------

                System.out.print( "Update the warranty? (y) Yes, (n) No ");

                while (true) {

                    // Read the answer and change it to lowercase
                    String warrInput =
                        K.nextLine().trim().toLowerCase();


                    // Make sure the user entered something
                    if (warrInput.isEmpty()) {

                        System.out.print( "Please enter 'y' or 'n': ");

                        continue;
                    }


                    // Take the first character entered
                    char Warranty = warrInput.charAt(0);


                    // If user enters y, update warranty
                    if (Warranty == 'y') {

                        System.out.print( "Indicate the new product warranty. "+ "Enter (1) for 6 months " + "or any other key for 2 years. ");

                        String warranty = K.nextLine();


                        // Set warranty to 6 months
                        if ("1".equals(warranty.trim())) {

                            storeItems[i].setWarranty(6);
                        }

                        // Otherwise set it to 24 months
                        else {

                            storeItems[i].setWarranty(24);
                        }

                        break;
                    }


                    // If user enters n, leave warranty unchanged
                    else if (Warranty == 'n') {

                        System.out.println("It won't be changed then" );

                        break;
                    }

                    // Anything other than y or n is invalid
                    else {

                        System.out.print("Invalid character entered! Try again (y/n): ");
                    }
                }


                // ---------------- PRICE UPDATE ----------------

                System.out.print( "Update the price? (y) Yes, (n) No ");

                while (true) {

                    String costInput =
                        K.nextLine().trim().toLowerCase();


                    // Check if nothing was entered
                    if (costInput.isEmpty()) {

                        System.out.print( "Please enter 'y' or 'n': " );

                        continue;
                    }

                    // Get the first character
                    char cost = costInput.charAt(0);


                    // If y, update the price
                    if (cost == 'y') {

                        System.out.print("Enter the new price for >> "+ storeItems[i].getProductName()+ " " );

                        double p = K.nextDouble();

                        K.nextLine();

                        // Save the new price
                        storeItems[i].setPrice(p);

                        break;
                    }


                    // If n, leave price unchanged
                    else if (cost == 'n') {

                        System.out.println("you may proceed" );

                        break;
                    }


                    // Invalid answer
                    else {

                        System.out.print("Invalid character entered! Try again (y/n): ");
                    }
                }


                // ---------------- STOCK UPDATE ----------------

                System.out.print( "Update the stock level? (y) Yes, (n) No " );

                while (true) {

                    String choiceInput =
                        K.nextLine().trim().toLowerCase();


                    // Check if nothing was entered
                    if (choiceInput.isEmpty()) {

                        System.out.print("Please enter 'y' or 'n': ");

                        continue;
                    }


                    // Get the first character
                    char stock = choiceInput.charAt(0);


                    // If y, update stock
                    if (stock == 'y') {

                        while (true) {

                            System.out.print(
                                "Enter the new stock level for "
                                + storeItems[i].getProductName()
                                + " >> "
                            );

                            int st = K.nextInt();

                            K.nextLine();


                            // Only accept zero or positive stock
                            if (st >= 0) {

                                // Save new stock level
                                storeItems[i].setStockLevels(st);

                                break;
                            }

                            else {

                                System.out.println(  "Stock cannot be negative."  );
                            }
                        }

                        break;
                    }


                    // If n, leave stock unchanged
                    else if (stock == 'n') {

                        System.out.println("Stock level left unchanged." );

                        break;
                    }


                    // Invalid answer
                    else {

                        System.out.print("Invalid character entered! "+ "Enter (y) for Yes or (n) for No: " );
                    }
                }


                // Tell the user the update is finished
                System.out.println( "Product details updated successfully." );

                // Stop the method because the product has been updated
                return;
            }
        }


        // If no matching product code was found
        if (!code) {

            System.out.println(  "Product not found" );
        }
    }


    // This method prints all stored products
    public static void PrintProductReport() {

        System.out.println("PRODUCT REPORT");

        System.out.println("=====================================================================================");


        // Check if there are no products
        if (ReportData.index == 0) {

            System.out.println(  "No products available.");

            System.out.println("");

            // Stop because there is nothing to report
            return;
        }


        // Variable used to calculate total value
        double total = 0;


        // Go through every stored product
        for (int i = 0; i < ReportData.index; i++) {

            // Price × stock gives the value of that product's stock
            total +=
                storeItems[i].getPrice()
                * storeItems[i].getstockLevels();


            // Display product number
            System.out.println( "PRODUCT " + (i + 1));

            System.out.println(   "-------------------------------------------------------------------------------------" );

            System.out.println( "PRODUCT CODE >> " + storeItems[i].getProductCode() );

            System.out.println("PRODUCT NAME >> " + storeItems[i].getProductName() );


            // Convert warranty months to years
            double warranty =
                storeItems[i].getWarranty() / 12;


            System.out.println("PRODUCT WARRANTY >> " + warranty  + " years");

            System.out.println("PRODUCT CATEGORY >> " + CategName(storeItems[i].getCategory()) );

            System.out.println( "PRODUCT PRICE >> "+ storeItems[i].getPrice());

            System.out.println("PRODUCT STOCK LEVELS >> " + storeItems[i].getstockLevels());

            System.out.println( "PRODUCT SUPPLIER >> "  + storeItems[i].getSupplier());

            System.out.println( "-------------------------------------------------------------------------------------");
        }


        System.out.println( "==================================================================================");


        // Display number of stored products
        System.out.println(  "TOTAL PRODUCT COUNT: "+ ReportData.index );


        // Display total value of all products
        System.out.println( "TOTAL PRODUCT VALUE: R "+ total );


        // Calculate average product value
        double average =
            total / ReportData.index;


        // Display average
        System.out.println( "AVERAGE PRODUCT VALUE: R "+ average );


        System.out.println( "==================================================================================");
    }


    // This method changes the category number into a category name
    public static String CategName(int category) {

        switch (category) {

            case 1:
                return "Desktop Computer";

            case 2:
                return "Laptop";

            case 3:
                return "Tablet";

            case 4:
                return "Printer";

            case 5:
                return "Gaming Console";

            default:
                return "";
        }
    }


    // This method closes the whole application
    public static void ExitApplication() {

        System.exit(0);
    }
}