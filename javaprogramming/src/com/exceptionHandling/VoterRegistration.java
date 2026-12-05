package com.exceptionHandling;

public class VoterRegistration {

    private String voterId;
    private String name;
    private int age;

    // Constructor
    public VoterRegistration(String voterId, String name, int age) {
        this.voterId = voterId;
        this.name = name;
        this.age = age;
    }

    // Validation method
    public void validateVoter() {

        // Voter ID validation
        if (voterId == null || !voterId.matches("[A-Za-z0-9]{6}")) {
            throw new InvalidVoterIdException(
                "Spects techuko po ra voter Id ledhu lekka neku voter id ne ledha."
            );
        }

        // Age validation
        if (age < 18) {
            throw new MinimumAgeException(
                "Rai nenu avvaru allow chesaru thai"
            );
        }

        // Name validation
        if (name == null) {
            throw new NullPointerException(
                "OOru peru leni na kodaka peru type chey ra"
            );
        }

        System.out.println("Vote Successfully Captured");
    }
}