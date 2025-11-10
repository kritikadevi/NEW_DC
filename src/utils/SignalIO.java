package utils;
import java.util.*;

public class SignalIO {
    public static int[] getDigitalInput(Scanner sc) {
        while (true) {
            System.out.print("Enter binary stream (e.g. 1011001): ");
            String str = sc.next();
        try {
            return parseDigitalInput(str);
        } catch (IllegalArgumentException ex) {
            System.out.println("Invalid input: " + ex.getMessage() + ". Please enter only 0 and 1.");
        }
    }
    }

    /**
     * Parse a binary string consisting only of '0' and '1' into an int[] of 0/1 values.
     * Throws IllegalArgumentException on invalid input.
     */
    public static int[] parseDigitalInput(String str) {
        if (str == null) throw new IllegalArgumentException("input is null");
        str = str.trim();
        if (str.length() == 0) return new int[0];
        int[] arr = new int[str.length()];
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c != '0' && c != '1') throw new IllegalArgumentException("found '" + c + "'");
            arr[i] = c - '0';
        }
        return arr;
    }
}
