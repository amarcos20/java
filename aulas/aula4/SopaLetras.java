import java.util.Scanner;

public class SopaLetras {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int linhas = in.nextInt();
        int colunas = in.nextInt();
        in.nextLine(); 

        // Lê a sopa de letras
        char[][] sopa = new char[linhas][colunas];
        for (int i = 0; i < linhas; i++) {
            String linha = in.nextLine();
            for (int j = 0; j < colunas; j++) {
                sopa[i][j] = linha.charAt(j);
            }
        }

        int numPalavras = Integer.parseInt(in.nextLine());
        String[] palavras = new String[numPalavras];
        for (int i = 0; i < numPalavras; i++) {
            palavras[i] = in.nextLine();
        }

        boolean[][] marcada = new boolean[linhas][colunas];

        
        for (String palavra : palavras) {
            procurarHorizontal(sopa, marcada, palavra);
            procurarVertical(sopa, marcada, palavra);
        }

        // Imprime o resultado
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                System.out.print(marcada[i][j] ? sopa[i][j] : '.');
            }
            System.out.println();
        }

        in.close();
    }

    public static void procurarHorizontal(char[][] sopa, boolean[][] marcada, String palavra) {
        int linhas = sopa.length;
        int colunas = sopa[0].length;
        int len = palavra.length();

        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j <= colunas - len; j++) {
                boolean achou = true;
                for (int k = 0; k < len; k++) {
                    if (sopa[i][j + k] != palavra.charAt(k)) {
                        achou = false;
                        break;
                    }
                }
                if (achou) {
                    for (int k = 0; k < len; k++) {
                        marcada[i][j + k] = true;
                    }
                }
            }
        }
    }

    public static void procurarVertical(char[][] sopa, boolean[][] marcada, String palavra) {
        int linhas = sopa.length;
        int colunas = sopa[0].length;
        int len = palavra.length();

        for (int i = 0; i <= linhas - len; i++) {
            for (int j = 0; j < colunas; j++) {
                boolean achou = true;
                for (int k = 0; k < len; k++) {
                    if (sopa[i + k][j] != palavra.charAt(k)) {
                        achou = false;
                        break;
                    }
                }
                if (achou) {
                    for (int k = 0; k < len; k++) {
                        marcada[i + k][j] = true;
                    }
                }
            }
        }
    }
}


