import java.util.*;

public class JogoTurtle {
    private char[][] grelha;
    private int x = 0, y = 0;
    private String direcao = "E";
    private boolean canetaBaixa = false;

    public JogoTurtle() {
        Scanner input = new Scanner(System.in);
        int flag = input.nextInt();
        int lins = input.nextInt();
        int cols = input.nextInt();
        input.nextLine();

        grelha = new char[lins][cols];
        for (int i = 0; i < lins; i++) {
            Arrays.fill(grelha[i], '.');
        }

        while (true) {
            String linha = input.nextLine();
            if (linha.equals("end")) break;

            if (linha.equals("U")) {
                canetaBaixa = false;
            } else if (linha.equals("D")) {
                canetaBaixa = true;
                grelha[y][x] = '*';
            } else if (linha.equals("L")) {
                direcao = virarEsquerda(direcao);
            } else if (linha.equals("R")) {
                direcao = virarDireita(direcao);
            } else if (linha.startsWith("F")) {
                int passos = Integer.parseInt(linha.split(" ")[1]);
                mover(passos, lins, cols);
            }
        }

        if (flag == 0) {
            imprimirGrelha();
        } else if (flag == 1) {
            analisarImagem();
        } else if (flag == 2) {
            int n = input.nextInt();
            int m = input.nextInt();
            input.nextLine();
            char[][] padrao = new char[n][m];
            for (int i = 0; i < n; i++) {
                padrao[i] = input.nextLine().toCharArray();
            }
            System.out.println(procurarPadrao(padrao) ? "Sim" : "Nao");
        }
    }

    private void mover(int passos, int lins, int cols) {
        for (int i = 0; i < passos; i++) {
            int novoX = x, novoY = y;
            switch (direcao) {
                case "N": novoY--; break;
                case "S": novoY++; break;
                case "E": novoX++; break;
                case "W": novoX--; break;
            }
            if (novoX >= 0 && novoX < cols && novoY >= 0 && novoY < lins) {
                x = novoX;
                y = novoY;
                if (canetaBaixa) grelha[y][x] = '*';
            } else {
                break;
            }
        }
    }

    private String virarEsquerda(String dir) {
        switch (dir) {
            case "N": return "W";
            case "W": return "S";
            case "S": return "E";
            case "E": return "N";
        }
        return dir;
    }

    private String virarDireita(String dir) {
        switch (dir) {
            case "N": return "E";
            case "E": return "S";
            case "S": return "W";
            case "W": return "N";
        }
        return dir;
    }

    private void imprimirGrelha() {
    for (char[] linha : grelha) {
        for (int i = 0; i < linha.length; i++) {
            System.out.print(linha[i]);
            if (i < linha.length - 1) System.out.print(" ");
        }
        System.out.println();
    }
}
    

    private void analisarImagem() {
        int marcadas = 0;
        int linhasSemMarca = 0;
        int colunasSemMarca = 0;

        for (char[] linha : grelha) {
            boolean temMarca = false;
            for (char c : linha) {
                if (c == '*') {
                    marcadas++;
                    temMarca = true;
                }
            }
            if (!temMarca) linhasSemMarca++;
        }

        for (int col = 0; col < grelha[0].length; col++) {
            boolean temMarca = false;
            for (int lin = 0; lin < grelha.length; lin++) {
                if (grelha[lin][col] == '*') {
                    temMarca = true;
                    break;
                }
            }
            if (!temMarca) colunasSemMarca++;
        }

        int total = grelha.length * grelha[0].length;
        int percentagem = (marcadas * 100) / total;
        System.out.println(percentagem + " " + linhasSemMarca + " " + colunasSemMarca);
    }

    private boolean procurarPadrao(char[][] padrao) {
        int n = padrao.length;
        int m = padrao[0].length;
        int lins = grelha.length;
        int cols = grelha[0].length;

        for (int i = 0; i <= lins - n; i++) {
            for (int j = 0; j <= cols - m; j++) {
                boolean igual = true;
                for (int pi = 0; pi < n; pi++) {
                    for (int pj = 0; pj < m; pj++) {
                        if (grelha[i + pi][j + pj] != padrao[pi][pj]) {
                            igual = false;
                            break;
                        }
                    }
                    if (!igual) break;
                }
                if (igual) return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        new JogoTurtle();
    }
}
