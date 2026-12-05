package com.consolebasedapplication;

import java.util.Scanner;

public class SuperMarket1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("------Welcome to RSM SuperMart------");
        String yn="";
        double price = 0;
        do {
            System.out.println("\nWelcome to RSM Fashions");
            System.out.println("Enter the Gender : ");
            String gender = sc.next().toUpperCase();
            switch (gender) {
                case "MALE":
                    String myn="";
                    do {
                        System.out.println("\n---- Male Outfits ----");
                        System.out.println("Enter the type of Cloth: ");
                        String type = sc.next().toUpperCase();
                        switch (type) {
                            case "LINEN":
                                String lyn="";
                                do {
                                    System.out.println("\nEnter the outfit type: ");
                                    String otype = sc.next().toUpperCase();
                                    switch (otype) {
                                        case "SHIRTS":
                                            String oyn="";
                                            do {
                                                System.out.println("\nEnter the Shirt brand:");
                                                String brand = sc.next().toUpperCase();
                                                switch (brand) {
                                                    case "LEE":
                                                        String byn="";
                                                        do {
                                                            System.out.println("\nEnter the size:");
                                                            int size = sc.nextInt();
                                                            switch (size) {
                                                                case 36:
                                                                    System.out.println(
                                                                            "You have chosen Extra Small size shirt");
                                                                    price = chooseColor(sc, price, 1000);
                                                                    break;
                                                                case 38:
                                                                    System.out.println(
                                                                            "You have chosen Small size shirt");
                                                                    price = chooseColor(sc, price, 1100);
                                                                    break;
                                                                case 40:
                                                                    System.out.println(
                                                                            "You have chosen Medium size shirt");
                                                                    price = chooseColor(sc, price, 900);
                                                                    break;
                                                                case 42:
                                                                    System.out.println(
                                                                            "You have chosen Large size shirt");
                                                                    price = chooseColor(sc, price, 800);
                                                                    break;
                                                                case 44:
                                                                    System.out.println(
                                                                            "You have chosen Extra Large size shirt");
                                                                    price = chooseColor(sc, price, 1300);
                                                                    break;
                                                                case 46:
                                                                    System.out.println(
                                                                            "You have chosen XX-Large size shirt");
                                                                    price = chooseColor(sc, price, 1400);
                                                                    break;
                                                                default:
                                                                    System.out.println(
                                                                            "The entered size is not available.");
                                                            }
                                                            System.out.println(
                                                                    "Do you want another shirt from the same brand? (yes/no)");
                                                            byn = sc.next();

                                                        } while (byn.equalsIgnoreCase("yes"));

                                                        break;

                                                    default:

                                                        System.out.println(
                                                                "The entered brand is not available.");
                                                }

                                                System.out.println(
                                                        "Do you want to continue in shirts? (yes/no)");

                                                oyn = sc.next();

                                            } while (oyn.equalsIgnoreCase("yes"));

                                            break;

                                        default:

                                            System.out.println(
                                                    "The entered outfit type is not available.");
                                    }

                                    System.out.println(
                                            "Do you want to continue in linen shirts? (yes/no)");

                                    lyn = sc.next();

                                } while (lyn.equalsIgnoreCase("yes"));

                                break;

                            default:

                                System.out.println(
                                        "The entered cloth type is not available.");
                        }

                        System.out.println(
                                "Do you want to continue in male category? (yes/no)");

                        myn = sc.next();

                    } while (myn.equalsIgnoreCase("yes"));

                    break;

                default:

                    System.out.println(
                            "The entered gender is not available.");
            }

            System.out.println("\nPress yes to continue / no to exit:");
            yn = sc.next();

        } while (yn.equalsIgnoreCase("yes"));

        System.out.println("\nTotal Bill Amount: " + price);

        sc.close();
    }


    public static double chooseColor(Scanner sc, double price, double amount) {

        String cyn="";

        do {

            System.out.println("\nChoose the color of shirt:");
            System.out.println("Available colors: RED, GREEN, YELLOW, PINK, BLUE, VIOLET");

            String color = sc.next().toUpperCase();

            switch (color) {

                case "RED":
                    System.out.println("The shirt color is Red");
                    price = price + amount;
                    break;

                case "GREEN":
                    System.out.println("The shirt color is Green");
                    price = price + amount;
                    break;

                case "YELLOW":
                    System.out.println("The shirt color is Yellow");
                    price = price + amount;
                    break;

                case "PINK":
                    System.out.println("The shirt color is Pink");
                    price = price + amount;
                    break;

                case "BLUE":
                    System.out.println("The shirt color is Blue");
                    price = price + amount;
                    break;

                case "VIOLET":
                    System.out.println("The shirt color is Violet");
                    price = price + amount;
                    break;

                default:
                    System.out.println("The shirt color is not available.");
            }

            System.out.println("Do you want to choose another color of the same size shirt? (yes/no)");

            cyn = sc.next();

        } while (cyn.equalsIgnoreCase("yes"));

        return price;
    }
}

