package com.example.sangvie.utils;

import java.util.Arrays;
import java.util.List;

public class BloodCompatibilityUtil {

    /**
     * Checks if a donor with donorBloodGroup can donate to a recipient with recipientBloodGroup.
     */
    public static boolean canDonate(String donorBloodGroup, String recipientBloodGroup) {
        if (donorBloodGroup == null || recipientBloodGroup == null) {
            return false;
        }

        String donor = donorBloodGroup.trim().toUpperCase();
        String recipient = recipientBloodGroup.trim().toUpperCase();

        switch (donor) {
            case "O-":
                // O- can donate to all
                return true;
            case "O+":
                return Arrays.asList("O+", "A+", "B+", "AB+").contains(recipient);
            case "A-":
                return Arrays.asList("A-", "A+", "AB-", "AB+").contains(recipient);
            case "A+":
                return Arrays.asList("A+", "AB+").contains(recipient);
            case "B-":
                return Arrays.asList("B-", "B+", "AB-", "AB+").contains(recipient);
            case "B+":
                return Arrays.asList("B+", "AB+").contains(recipient);
            case "AB-":
                return Arrays.asList("AB-", "AB+").contains(recipient);
            case "AB+":
                return recipient.equals("AB+");
            default:
                return false;
        }
    }

    /**
     * Returns a list of compatible recipient blood groups for a given donor blood group.
     */
    public static List<String> getCompatibleRecipients(String donorBloodGroup) {
        if (donorBloodGroup == null) return Arrays.asList();
        switch (donorBloodGroup.trim().toUpperCase()) {
            case "O-":
                return Arrays.asList("O-", "O+", "A-", "A+", "B-", "B+", "AB-", "AB+");
            case "O+":
                return Arrays.asList("O+", "A+", "B+", "AB+");
            case "A-":
                return Arrays.asList("A-", "A+", "AB-", "AB+");
            case "A+":
                return Arrays.asList("A+", "AB+");
            case "B-":
                return Arrays.asList("B-", "B+", "AB-", "AB+");
            case "B+":
                return Arrays.asList("B+", "AB+");
            case "AB-":
                return Arrays.asList("AB-", "AB+");
            case "AB+":
                return Arrays.asList("AB+");
            default:
                return Arrays.asList();
        }
    }
}
