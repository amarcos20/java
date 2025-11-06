import java.util.Scanner;

public class ReadNumbers {

   // Escrever os numeros guardados num array no stdout
   static void writeArray(int v[]) {
      for (int i=0; i<v.length; i++)          
         System.out.println("v[" + i + "] = " + v[i]);      
   }
   static int amplitude(int v[], int n){
    int max = v[0];
    int min = v[0];
    for (int i=1;i<n;i++) {
        if (v[i]>max) max = v[i];
        if (v[i]<min) min = v[i];
        }
        return max-min;
    }
    static double media(int v[], int n) {
        double soma = 0;
        for (int i=0; i<n; i++){
            soma += v[i];
        }
        return (double) soma / n ;
    } 
   
   public static void main(String[] args) {

      Scanner stdin = new Scanner(System.in);

      int v[] = new int[10];     // Cria um novo array com espaço para 10 inteiros           
      int n = stdin.nextInt();   // Ler a quantidade de numeros que se seguem
      
      for (int i=0; i<n; i++)    // Ler os numeros a partir do stdin
         v[i] = stdin.nextInt();
      
      writeArray(v);
      int amp = amplitude(v,n);
      System.out.println(amp);  
      
      double media = media(v,n);   
      System.out.println(media);
              // Chamar procedimento que escreve
   }
}
