<<<<<<< HEAD

import encoder.*;
=======
import utils.*;
import encoder.*;

>>>>>>> a980a5c568bbb936dbf9519e136df4b6b318b89c
import java.util.*;
import utils.*;
import utils.Decoder.*;

public class Main {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        System.out.println("=== DIGITAL SIGNAL GENERATOR ===");

        System.out.print("Enter input type (analog/digital): ");
        String type = sc.next().toLowerCase();

        int[] digitalData;

        // Input selection
        if (type.equals("analog")) {
            System.out.print("Choose modulation (PCM/DM): ");
            String modType = sc.next().toUpperCase();

            if (modType.equals("PCM")) {
                digitalData = PCM.performPCM(sc);
            } else {
                digitalData = PCM.performDeltaModulation(sc);
            }

        } else {
            digitalData = SignalIO.getDigitalInput(sc);
        }

        // Encoding Menu
        System.out.println("\nChoose Line Encoding Scheme:");
        System.out.println("1. NRZ-L\n2. NRZ-I\n3. Manchester\n4. Differential Manchester\n5. AMI");

        int choice = sc.nextInt();
        int[] encoded = null;

        switch (choice) {
            case 1:
                encoded = LineEncoder.nrzl(digitalData);
                break;

            case 2:
                encoded = LineEncoder.nrzi(digitalData);
                break;

            case 3:
                encoded = LineEncoder.manchester(digitalData);
                break;

            case 4:
                encoded = LineEncoder.diffManchester(digitalData);
                break;

            case 5:
                System.out.print("Apply Scrambling? (yes/no): ");
                String scr = sc.next();
                String typeScr = null;
                if (scr.equalsIgnoreCase("yes") || scr.equalsIgnoreCase("y")) {
                    System.out.print("Type (B8ZS/HDB3): ");
                    typeScr = sc.next().toUpperCase();
                }
                encoded = LineEncoder.ami(digitalData, typeScr);
                break;

            default:
                System.out.println("Invalid choice!");
                System.exit(0);
        }

<<<<<<< HEAD
        // Outputs
        System.out.println("\nDigital Data Stream: " + Arrays.toString(digitalData));
        System.out.println("Longest Palindrome: " + Utils.longestPalindrome(Arrays.toString(digitalData)));

=======
        StringBuilder sb = new StringBuilder();
        for (int bit : digitalData) {
            sb.append(bit);
        }
        String digitalDataString = sb.toString();
        System.out.println("\nDigital Data Stream: " + Arrays.toString(digitalData));
        System.out.println("Longest Palindrome: " + Utils.longestPalindrome(digitalDataString));
>>>>>>> a980a5c568bbb936dbf9519e136df4b6b318b89c
        System.out.println("\nEncoded Signal: " + Arrays.toString(encoded));

        // Plot Encoded Waveform
        WaveformPlotter.displayWaveform(encoded, "Encoded Signal");

        System.out.print("\nDo you want to decode? (yes/no): ");
<<<<<<< HEAD
        String decodeChoice = sc.next();
        if (decodeChoice.equalsIgnoreCase("yes") || decodeChoice.equalsIgnoreCase("y")) {
            int[] decoded = Decoder.decode(encoded, choice);
=======
        if (sc.next().equalsIgnoreCase("yes")) {
            int[] decoded = encoder.Decoder.decode(encoded, choice);
>>>>>>> a980a5c568bbb936dbf9519e136df4b6b318b89c
            System.out.println("Decoded Data: " + Arrays.toString(decoded));

            WaveformPlotter.displayWaveform(decoded, "Decoded Signal");
        }

        }
    }
}
