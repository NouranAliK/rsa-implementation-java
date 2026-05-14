
package RSAAlgorithm;

public class Operations {

    // 1 (GCD)
    public static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    // 2. (base ^ exp) % mod 
    public static long modPow(long base, long exp, long mod) {
        long result = 1;
        base = base % mod;

        while (exp > 0) {
            if (exp % 2 == 1) {
                result = (result * base) % mod;
            }
            base = (base * base) % mod;
            exp = exp / 2;
        }
        return result;
    }

    // 3. Calculate d
    public static int calculateD(int e, int phi) {
        for (int d = 1; d < phi; d++) {
            if ((d * e) % phi == 1) {
                return d;
            }
        }
        return -1;
    }
    // Prime Check
   public static boolean isPrime(int num) {
     if(num <= 1)
        return false;
     if(num == 2)
        return true;
     if(num % 2==0)
        return false;
      
    for (int i = 3; i*i <= num; i+=2) {
        if (num % i == 0)
            return false;
    }
    return true;
}
}
