package com.exceptionHandling;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Voter ID:");
        String voterId = sc.nextLine();

        System.out.println("Enter Name:");
        String name = sc.nextLine();

        System.out.println("Enter Age:");
        int age = sc.nextInt();

        try {

            VoterRegistration voter =
                new VoterRegistration(voterId, name, age);

            voter.validateVoter();

        }
        catch (InvalidVoterIdException e) {
            System.out.println(e.getMessage());
        }
        catch (MinimumAgeException e) {
            System.out.println(e.getMessage());
        }
        catch (NullPointerException e) {
            System.out.println(e.getMessage());
        }
    }
}
