package RSAAlgorithm;

import RSAAlgorithm.Operations;
import java.util.ArrayList;
import java.util.Scanner;

public class SimpleRSA {

    // encrypt the massage
  static ArrayList<Long> encrypt(String message, int e, int n) {
    ArrayList<Long> encrypted = new ArrayList<>();

    for (int i = 0; i < message.length(); i++) {
        char ch = message.charAt(i);

        int m = (int) ch; // ASCII value
        long c = Operations.modPow(m, e, n);
        encrypted.add(c);
    }
    return encrypted;
}
    //  decrypt the massage
  static String decrypt(ArrayList<Long> encrypted, int d, int n) {
    StringBuilder decrypted = new StringBuilder();

    for (long c : encrypted) {
        long m = Operations.modPow(c, d, n);
        char ch = (char) m; // back to character
        decrypted.append(ch);
    }
    return decrypted.toString();
}



    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // inter p , q
        System.out.print("Enter p (prime): ");
        int p = sc.nextInt();

        System.out.print("Enter q (prime): ");
        int q = sc.nextInt();

        if (!Operations.isPrime(p) || !Operations.isPrime(q)) {
        System.out.println("Error: p and q must be PRIME numbers!");
        return; // stop program
    }
        // calculate n , phi
        int n = p * q;
        int phi = (p - 1) * (q - 1);

        // choose e
        int e;
        for (e = 2; e < phi; e++) {
            if (Operations.gcd(e, phi) == 1)
                break;
        }

        //  d
        int d = Operations.calculateD(e, phi);

      
        System.out.println("\nPublic Key (n, e): (" + n + ", " + e + ")");
        System.out.println("Private Key (n, d): (" + n + ", " + d + ")");

        sc.nextLine(); 
        System.out.print("\nEnter message: ");
        String message = sc.nextLine();

        // encrypted massage
        ArrayList<Long> encrypted = encrypt(message, e, n);
        System.out.println("\nEncrypted Message:");
        System.out.println(encrypted);

        // decrypted massage
        String decrypted = decrypt(encrypted, d, n);
        System.out.println("\nDecrypted Message:");
        System.out.println(decrypted);
    }
}

