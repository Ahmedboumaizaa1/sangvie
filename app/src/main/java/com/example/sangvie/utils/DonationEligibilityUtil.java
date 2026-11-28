package com.example.sangvie.utils;

import java.util.Calendar;
import java.util.Date;

public class DonationEligibilityUtil {

    // CNTS Tunisia guidelines: 56 days (8 weeks) for men, 84 days (12 weeks) for women
    public static final int REST_PERIOD_DAYS_MEN = 56;
    public static final int REST_PERIOD_DAYS_WOMEN = 84;

    /**
     * Calculates the next eligible donation date based on the last donation date and gender.
     */
    public static Date calculateNextEligibleDate(Date lastDonationDate, boolean isFemale) {
        if (lastDonationDate == null) {
            return new Date(); // Eligible now
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(lastDonationDate);
        int daysToAdd = isFemale ? REST_PERIOD_DAYS_WOMEN : REST_PERIOD_DAYS_MEN;
        calendar.add(Calendar.DAY_OF_YEAR, daysToAdd);
        return calendar.getTime();
    }

    /**
     * Checks if the donor is currently eligible to donate based on their last donation date.
     */
    public static boolean isEligible(Date lastDonationDate, boolean isFemale) {
        if (lastDonationDate == null) {
            return true;
        }
        Date nextEligible = calculateNextEligibleDate(lastDonationDate, isFemale);
        return new Date().after(nextEligible);
    }
}
