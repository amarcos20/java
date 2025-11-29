import java.util.*;
public class ED183{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int k=0;
        int soma = 0;
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        while(k<n){
            int valor = in.nextInt();
            if(valor < min){
                min = valor;
            }
            if(valor > max){
                max = valor;
            }
            soma += valor;
            k++;
        }
        System.out.printf("%.2f%n", (double)soma/n);
        System.out.println( max-min);

    }
}