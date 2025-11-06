import java.util.*;
public class Losango{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int size = in.nextInt();
        char[][] m = new char[size][size]; 
        int middle = size/2;
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                if(i==0||i==size-1){
                    m[i][j] = '=';
                }
                else if(j==0 || j==size-1){
                    m[i][j] = '|';
                }
                else{ m[i][j]='.';}
            }

        }
        for(int i=0;i<size;i++){
            int n_espacos = Math.abs(middle-i);
            int inicio = n_espacos;
            int fim = size-n_espacos;
            for(int j=inicio;j<fim;j++){
                m[i][j] = '#';
            }
        }

            
        for(int i=0;i<size;i++){
            int n_espacos = Math.abs(middle-i);
            for(int j=0;j<size;j++){
                System.out.print(m[i][j]);
            }
            System.out.println();
        }
            
    }
}