import java.util.*;
public class ED183{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int size = in.nextInt();
        int k=0;
        int soma = 0;
        int[] list = new int[size];
        int max = Integer.MIN_VALUE; 
        int min = Integer.MAX_VALUE;
        in.nextLine();
        while(k<size){
            if(in.hasNextInt()){
            list[k] = in.nextInt();
            if (list[k]>max){max = list[k];}
            if (list[k]<min){min = list[k];}
            soma += (list[k]);
            k++;
            }
            else{break;}
        }
        double media = (double)soma/size;
        int amplitude = Math.round(max-min);
        System.out.printf("%.2f\n",media);
        System.out.println(amplitude);


    }
}