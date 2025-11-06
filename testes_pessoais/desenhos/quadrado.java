import java.util.*;

public class quadrado {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Qual é a largura do quadrado (ímpar ≥ 3): ");
        int largura = scanner.nextInt();

        if (largura < 3 || largura % 2 == 0) {
            System.out.println("Por favor, insere um número ímpar maior ou igual a 3.");
            return;
        }

        char[][] matriz = new char[largura][largura];

        // 1️⃣ Preenche o quadrado com bordas
        for (int i = 0; i < largura; i++) {
            for (int j = 0; j < largura; j++) {
                if (i == 0 || i == largura - 1) {
                    matriz[i][j] = '-'; // topo e base
                } else if (j == 0 || j == largura - 1) {
                    matriz[i][j] = '|'; // lados
                } else {
                    matriz[i][j] = '#'; // interior vazio
                }
            }
        }

        // 2️⃣ Desenha o losango dentro do quadrado
        int meio = largura / 2;
        for (int i = 0; i < largura; i++) {
            int distancia = Math.abs(meio - i);
            int estrelas = largura - 2 * distancia;
            int inicio = distancia;
            int fim = largura - distancia;

            for (int j = inicio; j < fim; j++) {
                matriz[i][j] = '*';
            }
        }

        // 3️⃣ Imprime a matriz completa
        for (int i = 0; i < largura; i++) {
            for (int j = 0; j < largura; j++) {
                System.out.print(matriz[i][j]);
            }
            System.out.println();
        }

        scanner.close();
    }
}

   

