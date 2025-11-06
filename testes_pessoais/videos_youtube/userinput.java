import java.util.*;

public class userinput{
    public static void main(String[] args){
        int[] array = new int[10];  // Array de tamanho 10
        Random random = new Random();
        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(10) + 1;  // Gera número entre 1 e 10
        }
        int target = 2;
        boolean isFOUND = false;

        for(int i=0;i<array.length;i++){
            if(target==array[i]){ //STRING TEMOS DE USAR O MEODO EQUALS
                System.out.print("found it on " + i + "\n");
                isFOUND = true;
            }
        }
        if(!isFOUND){
            Sout("Fuck\n");
            
        }






        // scanner.close();
    }
}