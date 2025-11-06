import java.util.*;

public class JogoGalo {
    private char[][] jogo;
    private int n_linhas;

    public JogoGalo(Scanner in) {
        this.n_linhas = in.nextInt(); // Lê N
        in.nextLine(); // Consumir o restante da linha após nextInt()

        this.jogo = new char[n_linhas][n_linhas];

        for (int i = 0; i < n_linhas; i++) {
            String linha = in.nextLine();
            for (int j = 0; j < n_linhas; j++) {
                jogo[i][j] = linha.charAt(j);
            }
        }
    }

    private char verificarLinhasEColunas() {
        for (int i = 0; i < n_linhas; i++) {
            // Verificar linha
            char primeiroDaLinha = jogo[i][0];
            if (primeiroDaLinha == 'X' || primeiroDaLinha == 'O') {
                boolean linhaCompleta = true;
                for (int j = 1; j < n_linhas; j++) {
                    if (jogo[i][j] != primeiroDaLinha) {
                        linhaCompleta = false;
                        break;
                    }
                }
                if (linhaCompleta) return primeiroDaLinha;
            }

            // Verificar coluna
            char primeiroDaColuna = jogo[0][i];
            if (primeiroDaColuna == 'X' || primeiroDaColuna == 'O') {
                boolean colunaCompleta = true;
                for (int j = 1; j < n_linhas; j++) {
                    if (jogo[j][i] != primeiroDaColuna) {
                        colunaCompleta = false;
                        break;
                    }
                }
                if (colunaCompleta) return primeiroDaColuna;
            }
        }
        return '\0';
    }

    private char verificarDiagonais() {
        // Diagonal principal
        char primeiroPrincipal = jogo[0][0];
        if (primeiroPrincipal == 'X' || primeiroPrincipal == 'O') {
            boolean diagonalPrincipal = true;
            for (int i = 1; i < n_linhas; i++) {
                if (jogo[i][i] != primeiroPrincipal) {
                    diagonalPrincipal = false;
                    break;
                }
            }
            if (diagonalPrincipal) return primeiroPrincipal;
        }

        // Diagonal secundária
        char primeiroSecundario = jogo[0][n_linhas - 1];
        if (primeiroSecundario == 'X' || primeiroSecundario == 'O') {
            boolean diagonalSecundaria = true;
            for (int i = 1; i < n_linhas; i++) {
                if (jogo[i][n_linhas - 1 - i] != primeiroSecundario) {
                    diagonalSecundaria = false;
                    break;
                }
            }
            if (diagonalSecundaria) return primeiroSecundario;
        }

        return '\0';
    }

    private boolean temJogadasDisponiveis() {
        for (int i = 0; i < n_linhas; i++) {
            for (int j = 0; j < n_linhas; j++) {
                if (jogo[i][j] != 'X' && jogo[i][j] != 'O') {
                    return true;
                }
            }
        }
        return false;
    }

    public char verificarVencedor() {
        char vencedor = verificarLinhasEColunas();
        if (vencedor != '\0') return vencedor;

        vencedor = verificarDiagonais();
        if (vencedor != '\0') return vencedor;

        return '\0';
    }

    public void imprimirTabuleiro() {
        for (int i = 0; i < n_linhas; i++) {
            for (int j = 0; j < n_linhas; j++) {
                System.out.print(jogo[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        JogoGalo jogo1 = new JogoGalo(in);

        char vencedor = jogo1.verificarVencedor();
        if (vencedor == 'X' || vencedor == 'O') {
            System.out.println("Ganhou o " + vencedor);
        } else if (!jogo1.temJogadasDisponiveis()) {
            System.out.println("Empate");
        } else {
            System.out.println("Jogo em andamento");
        }

        in.close();
    }
}
