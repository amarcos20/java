import java.util.*;

public class losango{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int size = in.nextInt();
        int middle = size/2;
        char[][] matriz = new char[size][size];
        for (int i = 0; i < size; i++) {
            Arrays.fill(matriz[i], ' ');
        }

        for (int i=0;i<size;i++){
            int distancia = Math.abs(middle-i);
            int inicio = distancia;
            int fim = size-distancia;
            for(int j=inicio;j<fim;j++){
                matriz[i][j] = '#';
            }
        }

        for (int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                if (i==0 || i==size -1 ) {matriz[i][j]='_';}
                else if (j==0 || j==size-1 ) {matriz[i][j]='|';}
                }  
            }
        
        
        for (int i=0;i<size;i++){
            for(int j=0;j<size;j++) {          
                System.out.print(matriz[i][j]);
              }
              System.out.println();
        }
        }
    }

