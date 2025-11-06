import java.util.Scanner;

public class JogoVida {
    int lins;
    int cols;
    int iterations;
    char[][] grelha;

    public JogoVida(int lins, int cols, int iterations, char[][] grelhaInicial) {
        this.lins = lins;
        this.cols = cols;
        this.iterations = iterations;
        this.grelha = grelhaInicial;
    }

    public void simular() {
        for (int it = 0; it < iterations; it++) {
            char[][] novaGrelha = new char[lins][cols];

            for (int i = 0; i < lins; i++) {
                for (int j = 0; j < cols; j++) {
                    int vivos = contarVizinhos(i, j);

                    if (grelha[i][j] == 'O') {
                        // Célula viva
                        if (vivos < 2 || vivos > 3) {
                            novaGrelha[i][j] = '.'; // morre
                        } else {
                            novaGrelha[i][j] = 'O'; // continua viva
                        }
                    } else {
                        // Célula morta
                        if (vivos == 3) {
                            novaGrelha[i][j] = 'O'; // nasce
                        } else {
                            novaGrelha[i][j] = '.'; // continua morta
                        }
                    }
                }
            }

            grelha = novaGrelha; // atualiza para próxima geração
        }
    }

    private int contarVizinhos(int x, int y) {
        int vivos = 0;
        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                if (dx == 0 && dy == 0) continue; // ignorar a própria célula
                int nx = x + dx;
                int ny = y + dy;
                if (nx >= 0 && nx < lins && ny >= 0 && ny < cols) {
                    if (grelha[nx][ny] == 'O') vivos++;
                }
            }
        }
        return vivos;
    }

    public void imprimir() {
        for (int i = 0; i < lins; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(grelha[i][j]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int lins = input.nextInt();
        int cols = input.nextInt();
        int iterations = input.nextInt();
        input.nextLine(); // consumir o \n

        char[][] grelhaInicial = new char[lins][cols];
        for (int i = 0; i < lins; i++) {
            String linha = input.nextLine();
            for (int j = 0; j < cols; j++) {
                grelhaInicial[i][j] = linha.charAt(j);
            }
        }

        JogoVida jogo = new JogoVida(lins, cols, iterations, grelhaInicial);
        jogo.simular();
        jogo.imprimir();
    }
}
