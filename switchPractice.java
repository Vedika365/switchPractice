package org.example;

import javax.crypto.spec.PSource;
import java.util.Scanner;

public class switchPractice {
            public static void main(String[] args) {
                Scanner scanner = new Scanner(System.in);

                int productNumber;
                int quantity;
                double totalPrice = 0;

                while (true) {
                    System.out.print("Enter product number (1-5 or 0 to stop): ");
                    productNumber = scanner.nextInt();

                    if (productNumber == 0) {
                        break; // Sentinel value to stop the loop
                    }

                    if (productNumber < 1 || productNumber > 5) {
                        System.out.println("Invalid product number. Please enter a number between 1 and 5.");
                        continue;
                    }

                    System.out.print("Enter quantity sold: ");
                    quantity = scanner.nextInt();

                    totalPrice += findPrice(productNumber) * quantity;
                }

                System.out.printf("Total retail value of all products sold is: $%.2f%n", totalPrice);
            }

            // Method to return the price of a product
            public static double findPrice(int productNumber) {
                switch (productNumber) {
                    case 1:
                        return 2.98;
                    case 2:
                        return 4.50;
                    case 3:
                        return 9.98;
                    case 4:
                        return 4.49;
                    case 5:
                        return 6.87;
                    default:
                        return 0;
                }
            }
        }



