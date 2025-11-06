import java.util.Scanner;

public class primos {
    public static void main(String[] args) {
        Scanner stdin = new Scanner(System.in);
        int A = stdin.nextInt();
        int B = stdin.nextInt();

        boolean[] isPrime = new boolean[B + 1];
        for (int i = 2; i <= B; i++) {
            isPrime[i] = true;
        }

        // Crivo de Eratóstenes
        for (int p = 2; p * p <= B; p++) {
            if (isPrime[p]) {
                for (int multiple = p * p; multiple <= B; multiple += p) {
                    isPrime[multiple] = false;
                }
            }
        }

        // Contar primos no intervalo [A,B]
        int count = 0;
        for (int i = A; i <= B; i++) {
            if (isPrime[i]) {
                count++;
            }
        }

        System.out.println(count);
    }
}
