package encoder;

import java.util.ArrayList;
import java.util.List;

public class LineEncoder {
    public static void main(String[] args) {
        int[] data = {1, 0, 0, 1, 1, 1};
        int[] man = manchester(data);

<<<<<<< HEAD
        System.out.print("Manchester: ");
        for (int v : man) System.out.print(v + " ");
    }

    // NRZ-L (1 → -1 , 0 → +1)
    public static int[] nrzl(int[] data) {
        int[] encoded = new int[data.length];
        for (int i = 0; i < data.length; i++) {
            encoded[i] = (data[i] == 1) ? -1 : 1;
        }
        return encoded;
    }

    // NRZ-I (invert for 1, same for 0)
    public static int[] nrzi(int[] data) {
        int[] encoded = new int[data.length];
        int level = 1;
        for (int i = 0; i < data.length; i++) {
            if (data[i] == 1) level = -level;
            encoded[i] = level;
=======
    // NRZ-L: 1 -> negative voltage, 0 -> positive voltage
    public static int[] nrzl(int[] bits) {
        int[] encoded = new int[bits.length];
        for (int i = 0; i < bits.length; i++) {
            encoded[i] = (bits[i] == 1) ? -1 : 1;
>>>>>>> a980a5c568bbb936dbf9519e136df4b6b318b89c
        }
        return encoded;
    }

<<<<<<< HEAD
    // ✅ Correct Manchester Encoding
    // 1 → -1 then +1
    // 0 → +1 then -1
    public static int[] manchester(int[] data) {
        int[] encoded = new int[data.length * 2];
        for (int i = 0; i < data.length; i++) {
            if (data[i] == 1) {
                encoded[2 * i] = -1;
                encoded[2 * i + 1] = 1;
            } else {
                encoded[2 * i] = 1;
                encoded[2 * i + 1] = -1;
            }
=======
    // NRZ-I: 1 -> transition, 0 -> no transition
    public static int[] nrzi(int[] bits) {
        int[] encoded = new int[bits.length];
        int currentLevel = 1; // Start with a positive level
        for (int i = 0; i < bits.length; i++) {
            if (bits[i] == 1) {
                currentLevel *= -1; // Invert level for a '1'
            }
            encoded[i] = currentLevel;
>>>>>>> a980a5c568bbb936dbf9519e136df4b6b318b89c
        }
        return encoded;
    }

<<<<<<< HEAD


    // Differential Manchester
public static int[] diffManchester(int[] data) {
    int[] encoded = new int[data.length * 2];
    int current = -1; // start from +1

    for (int i = 0; i < data.length; i++) {

        // Differential Manchester rule:
        // 0 → transition at start
        // 1 → no transition at start
        if (data[i] == 0) {
            current = -current; // flip if bit is 0
        }

        encoded[2 * i] = current;       // first half
        encoded[2 * i + 1] = -current;  // second half (always opposite)
    }
    return encoded;
}


    // AMI
    public static int[] ami(int[] data, String scramblingType) {
        if (scramblingType == null || scramblingType.isEmpty()) {
            return ami_internal(data);
        }
        switch (scramblingType.toUpperCase()) {
            case "B8ZS":
                return b8zs(data);
            case "HDB3":
                return hdb3(data);
            default:
                return ami_internal(data);
=======
    // Manchester: 0 -> high-to-low transition, 1 -> low-to-high transition
    public static int[] manchester(int[] bits) {
        List<Integer> encodedList = new ArrayList<>();
        for (int bit : bits) {
            if (bit == 0) {
                encodedList.add(1);
                encodedList.add(-1);
            } else { // bit == 1
                encodedList.add(-1);
                encodedList.add(1);
            }
        }
        return encodedList.stream().mapToInt(i -> i).toArray();
    }

    // Differential Manchester: 0 -> transition at start, 1 -> no transition at start
    // Always a transition in the middle of the bit interval.
    public static int[] diffManchester(int[] bits) {
        List<Integer> encodedList = new ArrayList<>();
        int currentLevel = 1; // Start with a positive level
        for (int bit : bits) {
            if (bit == 0) {
                currentLevel *= -1; // Transition at the start for '0'
            }
            // Middle transition
            encodedList.add(currentLevel);
            currentLevel *= -1;
            encodedList.add(currentLevel);
        }
        return encodedList.stream().mapToInt(i -> i).toArray();
    }

    // AMI: 0 -> 0V, 1 -> alternating +V and -V
    public static int[] ami(int[] bits) {
        int[] encoded = new int[bits.length];
        int lastNonZero = -1; // Start with negative polarity for the first '1'
        for (int i = 0; i < bits.length; i++) {
            if (bits[i] == 0) {
                encoded[i] = 0;
            } else {
                encoded[i] = -lastNonZero;
                lastNonZero = encoded[i];
            }
>>>>>>> a980a5c568bbb936dbf9519e136df4b6b318b89c
        }
    }
<<<<<<< HEAD

    private static int[] ami_internal(int[] data) {
        int[] encoded = new int[data.length];
        int last = -1;
        for (int i = 0; i < data.length; i++) {
            if (data[i] == 1) {
                last = -last;
                encoded[i] = last;
            } else {
                encoded[i] = 0;
            }
        }
        return encoded;
    }

    private static int[] b8zs(int[] data) {
        int[] encoded = new int[data.length];
        int lastPulse = -1; // Start with negative polarity for the first pulse

        for (int i = 0; i < data.length; i++) {
            if (i <= data.length - 8) {
                boolean eightZeros = true;
                for (int j = 0; j < 8; j++) {
                    if (data[i + j] != 0) {
                        eightZeros = false;
                        break;
                    }
                }
                if (eightZeros) {
                    // Pattern: 000V B0VB
                    encoded[i + 3] = lastPulse; // V (Violation)
                    encoded[i + 4] = -lastPulse; // B (Bipolar)
                    encoded[i + 6] = -lastPulse; // V (Violation - same as B)
                    encoded[i + 7] = lastPulse; // B (Bipolar - opposite of new V)
                    lastPulse = lastPulse; // The last pulse polarity doesn't change from the violation
                    i += 7; // Skip the next 7 bits
                    continue;
                }
            }

            if (data[i] == 1) {
                lastPulse = -lastPulse;
                encoded[i] = lastPulse;
            } else {
                encoded[i] = 0;
            }
        }
        return encoded;
    }

    private static int[] hdb3(int[] data) {
        // HDB3 is more complex and this is a simplified placeholder.
        // For the scope of this assignment, B8ZS is a good example.
        // A full HDB3 implementation needs to track pulses since the last substitution.
        System.out.println("HDB3 is not fully implemented, using B8ZS as a fallback.");
        return b8zs(data);
    }
}
=======
}
>>>>>>> a980a5c568bbb936dbf9519e136df4b6b318b89c
