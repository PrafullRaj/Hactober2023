/*
 * Hamming Code in Java
 *
 * What is Hamming Code?
 * ----------------------
 * Hamming Code is an error-detecting and error-correcting code 
 * invented by Richard Hamming. 
 *
 * - It adds redundant "parity bits" at certain positions in a binary message.
 * - These parity bits help detect and correct single-bit errors.
 * - It is widely used in computer memory, communication systems, and data transmission.
 *
 * Example:
 * For 4 data bits (d1, d2, d3, d4), we add 3 parity bits (p1, p2, p4)
 * at positions that are powers of 2: 1, 2, 4...
 *
 * Final arrangement (7 bits total): p1 p2 d1 p4 d2 d3 d4
 *
 * If one bit is flipped during transmission, Hamming Code can 
 * detect the position and correct it automatically.
 *
 * This program:
 * 1. Takes binary input data.
 * 2. Generates Hamming code with parity bits.
 * 3. Simulates an error (optional).
 * 4. Detects and corrects the error.
 */

import java.util.Scanner;

public class HammingCode {

    // Function to calculate parity bits and generate Hamming code
    static int[] calculateHammingCode(int data[]) {
        int n = data.length;
        
        // Find how many parity bits are needed
        int r = 0;
        while (Math.pow(2, r) < (n + r + 1)) {
            r++;
        }

        int[] hammingCode = new int[n + r];
        int j = 0;

        // Place data bits and leave positions of parity bits
        for (int i = 1; i <= n + r; i++) {
            if ((i & (i - 1)) == 0) {
                hammingCode[i - 1] = 0; // Parity placeholder
            } else {
                hammingCode[i - 1] = data[j];
                j++;
            }
        }

        // Calculate parity bits
        for (int i = 0; i < r; i++) {
            int pos = (int) Math.pow(2, i);
            int parity = 0;
            for (int k = pos; k <= n + r; k++) {
                if (((k >> i) & 1) == 1) {
                    parity ^= hammingCode[k - 1];
                }
            }
            hammingCode[pos - 1] = parity;
        }

        return hammingCode;
    }

    // Function to detect and correct a single-bit error
    static void detectError(int hammingCode[]) {
        int r = 0;
        while (Math.pow(2, r) < (hammingCode.length + 1)) {
            r++;
        }

        int errorPos = 0;

        for (int i = 0; i < r; i++) {
            int pos = (int) Math.pow(2, i);
            int parity = 0;
            for (int k = pos; k <= hammingCode.length; k++) {
                if (((k >> i) & 1) == 1) {
                    parity ^= hammingCode[k - 1];
                }
            }
            if (parity != 0) {
                errorPos += pos;
            }
        }

        if (errorPos == 0) {
            System.out.println("✅ No error detected.");
        } else {
            System.out.println("⚠ Error detected at position: " + errorPos);
            // Correct error
            hammingCode[errorPos - 1] ^= 1;
            System.out.println("✅ Error corrected.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input binary data
        System.out.print("Enter number of data bits: ");
        int n = sc.nextInt();
        int[] data = new int[n];
        System.out.println("Enter data bits (space separated): ");
        for (int i = 0; i < n; i++) {
            data[i] = sc.nextInt();
        }

        // Encode with Hamming Code
        int[] hammingCode = calculateHammingCode(data);
        System.out.print("Hamming Code: ");
        for (int bit : hammingCode) {
            System.out.print(bit + " ");
        }
        System.out.println();

        // Introduce error (for demo)
        System.out.println("\nIntroduce error? (y/n): ");
        char choice = sc.next().charAt(0);
        if (choice == 'y') {
            System.out.print("Enter error position (1 to " + hammingCode.length + "): ");
            int pos = sc.nextInt();
            hammingCode[pos - 1] ^= 1; // flip bit
        }

        // Detect and correct
        detectError(hammingCode);

        System.out.print("Corrected Code: ");
        for (int bit : hammingCode) {
            System.out.print(bit + " ");
        }
    }
}
