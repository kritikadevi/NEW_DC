package utils.Decoder;

public class Decoder {

    public static int[] decode(int[] encoded, int scheme) {
        switch (scheme) {
            case 1: return decodeNRZL(encoded);
            case 2: return decodeNRZI(encoded);
            case 3: return decodeManchester(encoded);
            case 4: return decodeDiffManchester(encoded);
            case 5: return decodeAMI(encoded);
            default: return new int[0];
        }
    }

    private static int[] decodeNRZL(int[] e) {
        int[] d = new int[e.length];
        for (int i = 0; i < e.length; i++) d[i] = e[i] == 1 ? 0 : 1;
        return d;
    }

    private static int[] decodeNRZI(int[] e) {
        int[] d = new int[e.length];
        int prev = 1;
        for (int i = 0; i < e.length; i++) {
            d[i] = (e[i] != prev) ? 1 : 0;
            prev = e[i];
        }
        return d;
    }

    private static int[] decodeManchester(int[] e) {
        if (e.length % 2 != 0) {
            throw new IllegalArgumentException("Invalid Manchester encoded signal length");
        }
        int[] d = new int[e.length / 2];
        for (int i = 0; i < d.length; i++) {
            // Check for valid Manchester pattern (1,-1 for 1 and -1,1 for 0)
            if (e[2*i] == -1 && e[2*i + 1] == 1) { // low-to-high is 1
                d[i] = 1;
            } else if (e[2*i] == 1 && e[2*i + 1] == -1) { // high-to-low is 0
                d[i] = 0;
            } else {
                throw new IllegalArgumentException("Invalid Manchester encoding at position " + i);
            }
        }
        return d;
    }

    private static int[] decodeDiffManchester(int[] e) {
        int[] d = new int[e.length / 2];
        int prev = 1;
        for (int i = 0; i < d.length; i++) {
            d[i] = (e[2 * i] == prev) ? 0 : 1;
            prev = e[2 * i + 1];
        }
        return d;
    }

    private static int[] decodeAMI(int[] e) {
        int[] d = new int[e.length];
        for (int i = 0; i < e.length; i++) d[i] = e[i] != 0 ? 1 : 0;
        return d;
    }
}
