import java.util.*;
public class ED120{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int size = in.nextInt();
        int middle = size/2;
        char[][] m = new char[size][size];
        for(int i=0;i<size;i++){
            Arrays.fill(m[i],'.');
        }
        for(int i=0;i<size;i++){
            int distancia = Math.abs(middle-i);
            int inicio = distancia;
            int fim = size - distancia;
            for(int j=inicio;j<fim;j++){
                m[i][j] = '#';
            }
        }
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                System.out.print(m[i][j]);
            }
            System.out.println();
        }
    }
}