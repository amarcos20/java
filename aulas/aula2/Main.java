import java.util.Scanner;

public class Main {

   static int amplitude(int v[], int n){
      int max = v[0];
      int min = v[0];
      for (int i=1; i<n; i++) {
         if (v[i] > max) max = v[i];
         if (v[i] < min) min = v[i];
      }
      return max - min;
   }

   static double media(int v[], int n) {
      long soma = 0; // usar long para evitar overflow
      for (int i=0; i<n; i++) {
         soma += v[i];
      }
      return (double) soma / n;
   } 
   
   public static void main(String[] args) {
      Scanner stdin = new Scanner(System.in);

      int n = stdin.nextInt();   // quantidade de números
      int v[] = new int[n];      // criar array com tamanho exato

      for (int i=0; i<n; i++) {  
         v[i] = stdin.nextInt();
      }

      double m = media(v, n);
      int amp = amplitude(v, n);

      // saída no formato pedido
      System.out.printf("%.2f\n", m);
      System.out.println(amp);
   }
}
