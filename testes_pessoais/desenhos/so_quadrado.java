import java.util.*;

public class so_quadrado{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Qual é o tamanho : \n");
        int tamanho = scanner.nextInt();
        char[][] matriz = new char[tamanho][tamanho];
        for (int i=0;i<tamanho;i++){
            for (int j=0;j<tamanho;j++){
                if(i==0 || i==tamanho-1){
                    matriz[i][j]='$';
                }
                else if(j==0 || j==tamanho-1){
                    matriz[i][j]='$';
                }
                else{matriz[i][j]='%';}

            } 
        }

        int meio = tamanho/2;
        for (int i=0;i<tamanho;i++){
            int distancia = Math.abs(meio-i);
            int pintar = tamanho - distancia*i;
            int inicio = distancia;
            int fim = tamanho - distancia;
            for (int j=inicio;j<fim;j++){
                matriz[i][j] = 'a';
            }

            


        }
    
            for (int i = 0; i < tamanho; i++) {
                for (int j = 0; j < tamanho; j++) {
                    System.out.print(matriz[i][j]);
            }

            System.out.println();
        }

        scanner.close();

        }
 }