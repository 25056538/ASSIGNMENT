/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.main;

 /*
 * @author Sebola Kagiso 25056538
 */
// allows the user to enter a value in the terminal
import java.util.Scanner;

public class MAIN{

    public static void main(String[] args) {

        // Scanner reads what the user enters
        Scanner K = new Scanner(System.in);

        // Display the application heading
        System.out.println("BRIGHT FUTURE TECHNOLOGIES APPLICATION");
        System.out.println("**************************************");

        while (true) {

            System.out.println("");
            System.out.print("Enter (1) to launch menu or any other key to exit: ");

            // Store the user's input
            String value = K.nextLine();

            System.out.println("");

            // Check if the user entered 1 and use trim to ignore extra spaces
            if (value.trim().equals("1")){

                // Show the menu and save the user's choice
                int choice = Products.DisplayMenu();

                // Check the user's choice and run the matching case
                switch (choice) {

                    case 1:
                        Products.CaptureProduct();
                        break;

                    case 2:
                        Products.SearchProduct();
                        break;

                    case 3:
                        Products.UpdateProduct();
                        break;

                    case 4:
                        Products.DeleteProduct();
                        break;

                    case 5:
                        Products.PrintProductReport();
                        break;

                    case 6:
                        Products.ExitApplication();
                        return;

                    default:
                        System.out.println("Try again.");
                        
                }

            } else {

                // Exit if the user did not enter 1
                Products.ExitApplication();
                return;
            }
        }
    }
}