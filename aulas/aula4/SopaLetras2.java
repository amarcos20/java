import java.util.Scanner;

public class SopaLetras2{
    private int lins;
    private int cols;
    private char[][] matriz;
    private String[] palavras;

    public SopaLetras2(){
        Scanner in = new Scanner(System.in);
        lins = in.nextInt();
        cols = in.nextInt();
        this.matriz = new char[lins][cols];
        in.nextLine();
        for (int i=0;i<lins;i++){
            String linha = in.nextLine();
            for (int j=0;j<cols;j++){
                this.matriz[i][j] = linha.charAt(j);
            } 
        }
        int number_palavras = in.nextInt();
        in.nextLine();
        this.palavras = new String[number_palavras];
        for (int i=0;i<number_palavras;i++){
            this.palavras[i] = in.nextLine();
        }  
    }


    public String[] verificar_linhas(char[][] sopa){
        String[] linhas = new String[sopa.length *2];
        for (int i=0;i<sopa.length;i++){
            String normal = new String(sopa[i]);
            String reversa = new StringBuilder(normal).reverse().toString();
            linhas[i] = normal;
            linhas[i + sopa.length] = reversa;
        }
        return linhas;
    }

    public String[] verificar_colunas(char[][] sopa) {
        int linhas = sopa.length;
        int cols = sopa[0].length;
        String[] colunas = new String[cols * 2];
        for (int j = 0; j < cols; j++) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < lins; i++) {
                sb.append(sopa[i][j]);
            }
        String normal = sb.toString();
        String reversa = new StringBuilder(normal).reverse().toString();

        colunas[j] = normal;
        colunas[j + cols] = reversa;
        }
        return colunas;

    }

    boolean[][] marcada = new boolean[sopa.lins][sopa.cols];

    public void procurarPalavras(boolean[][] marcada) {
    for (String palavra : palavras) {
        for (int i = 0; i < lins; i++) {
            for (int j = 0; j < cols; j++) {
                // Horizontal esquerda → direita
                if (j + palavra.length() <= cols &&
                    verifica(palavra, i, j, 0, 1)) {
                    marca(marcada, i, j, 0, 1, palavra.length());
                }

                // Horizontal direita → esquerda
                if (j - palavra.length() + 1 >= 0 &&
                    verifica(palavra, i, j, 0, -1)) {
                    marca(marcada, i, j, 0, -1, palavra.length());
                }

                // Vertical cima → baixo
                if (i + palavra.length() <= lins &&
                    verifica(palavra, i, j, 1, 0)) {
                    marca(marcada, i, j, 1, 0, palavra.length());
                }

                // Vertical baixo → cima
                if (i - palavra.length() + 1 >= 0 &&
                    verifica(palavra, i, j, -1, 0)) {
                    marca(marcada, i, j, -1, 0, palavra.length());
                }
            }
        }
    }
}

private boolean verifica(String palavra, int i, int j, int di, int dj) {
    for (int k = 0; k < palavra.length(); k++) {
        if (matriz[i + k * di][j + k * dj] != palavra.charAt(k)) {
            return false;
        }
    }
    return true;
}

private void marca(boolean[][] marcada, int i, int j, int di, int dj, int len) {
    for (int k = 0; k < len; k++) {
        marcada[i + k * di][j + k * dj] = true;
    }
}



















    }












