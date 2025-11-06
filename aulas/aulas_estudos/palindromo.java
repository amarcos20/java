import java.util.*;
public class palindromo{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int num_palavras = in.nextInt();
        in.nextLine();
        System.out.println(num_palavras);
        for (int i=0;i<num_palavras;i++){
            String palavra = in.nextLine();
            palavra = palavra.toLowerCase().replaceAll("[^a-zA-Z]", ""); 
            StringBuilder sb = new StringBuilder(palavra);         
            String invertida = sb.reverse().toString();
            if (palavra.equals(invertida)){System.out.println("sim");}
            else{System.out.println("nao");}
        }
    }
}