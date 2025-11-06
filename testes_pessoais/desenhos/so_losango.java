import java.util.*;

public class so_losango{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Qual é a largura : \n");
        int tamanho = scanner.nextInt();
        int meio = tamanho/2;
        char[][] matriz = new char[tamanho][tamanho];

        for (int i = 0; i < tamanho; i++) {
            Arrays.fill(matriz[i], ' ');
        }
        
        for (int i=0;i<tamanho;i++){
            int distancia = Math.abs(meio-i);
            int inicio = distancia;
            int pintar = tamanho-distancia*i;
            int fim = tamanho-distancia;
            for (int j=inicio;j<fim;j++){
                matriz[i][j] = '*';
            }
        }

        for (int i=0;i<tamanho;i++){
            for (int j=0;j<tamanho;j++){
                System.out.print(matriz[i][j]); 
            }
            System.out.println();  
        }
        scanner.close();
    }
}