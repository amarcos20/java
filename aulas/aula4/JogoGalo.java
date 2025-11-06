import java.util.Scanner;

public class JogoGalo {
    int dimension;
    char[][] tabuleiro;

    public JogoGalo() {
        Scanner stdin = new Scanner(System.in);
        this.dimension = Integer.parseInt(stdin.nextLine());
        this.tabuleiro = new char[dimension][dimension];

        for (int i = 0; i < dimension; i++) {
            String linha = stdin.nextLine();
            for (int j = 0; j < dimension; j++) {
                this.tabuleiro[i][j] = linha.charAt(j);
            }
        }

        stdin.close();
    }

    public boolean vitoria(char jogador) {
        // Verificar linhas
        for (int i = 0; i < dimension; i++) {
            boolean linhaVencedora = true;
            for (int j = 0; j < dimension; j++) {
                if (tabuleiro[i][j] != jogador) {
                    linhaVencedora = false;
                    break;
                }
            }
            if (linhaVencedora) return true;
        }

        // Verificar colunas
        for (int j = 0; j < dimension; j++) {
            boolean colunaVencedora = true;
            for (int i = 0; i < dimension; i++) {
                if (tabuleiro[i][j] != jogador) {
                    colunaVencedora = false;
                    break;
                }
            }
            if (colunaVencedora) return true;
        }

        // Verificar diagonal principal
        boolean diagonalPrincipal = true;
        for (int i = 0; i < dimension; i++) {
            if (tabuleiro[i][i] != jogador) {
                diagonalPrincipal = false;
                break;
            }
        }
        if (diagonalPrincipal) return true;

        // Verificar diagonal secundária
        boolean diagonalSecundaria = true;
        for (int i = 0; i < dimension; i++) {
            if (tabuleiro[i][dimension - 1 - i] != jogador) {
                diagonalSecundaria = false;
                break;
            }
        }
        if (diagonalSecundaria) return true;

        return false;
    }

    public boolean jogoCompleto() {
        for (int i = 0; i < dimension; i++) {
            for (int j = 0; j < dimension; j++) {
                if (tabuleiro[i][j] == '.') {
                    return false; // Ainda há jogadas possíveis
                }
            }
        }
        return true;
    }
     public static void main(String[] args) {
        JogoGalo jogo = new JogoGalo();

        if (jogo.vitoria('X')) {
            System.out.println("Ganhou o X");
        } else if (jogo.vitoria('O')) {
            System.out.println("Ganhou o O");
        } else if (jogo.jogoCompleto()) {
            System.out.println("Empate");
        } else {
            System.out.println("Jogo incompleto");
        }
    }
}
