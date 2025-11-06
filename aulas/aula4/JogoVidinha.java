import java.util.Scanner;

class JogoVidinha {
    private int lins;
    private int cols;
    private char[][] m;
    private char[][] mnovo;
    private int[][] mvivos;

    JogoVidinha(int lins, int cols) {
        this.lins = lins;
        this.cols = cols;
        m = new char[lins][cols];
        mnovo = new char[lins][cols];
        mvivos = new int[lins][cols];
    }

    void ler(Scanner in) {
        for (int i=0; i<lins; i++) {
            String linha = in.next();
            for (int j=0; j<cols; j++) {
                m[i][j] = linha.charAt(j);
            }
        }
    }

    void contarvizinhos(){
        for (int i=0; i<lins; i++) {
            for (int j=0; j<cols; j++) {
                int vivos = 0;
                if (i>0 && j>0 && m[i-1][j-1] == 'O') vivos++; //Cima-Esquerda
                if (i>0 && m[i-1][j] == 'O') vivos++; //Cima
                if (i>0 && j<cols-1 && m[i-1][j+1] == 'O') vivos++; //Cima-Direita
                if (j>0 && m[i][j-1] == 'O') vivos++; //Esquerda
                if (j<cols-1 && m[i][j+1] == 'O') vivos++; //Direita
                if (i<lins-1 && j>0 && m[i+1][j-1] == 'O') vivos++; //Baixo-Esquerda
                if (i<lins-1 && m[i+1][j] == 'O') vivos++; //Baixo
                if (i<lins-1 && j<cols-1 && m[i+1][j+1] == 'O') vivos++; //Baixo-Direita

                mvivos[i][j] = vivos;
            }
        }
    }



    void novotabuleiro() {
        for (int i=0; i<lins; i++) {
            for (int j=0; j<cols; j++) {
                if (m[i][j] == 'O') {
                    if (mvivos[i][j]<2) {
                        mnovo[i][j] = '.';   
                    } else if (mvivos[i][j] <4) {
                        mnovo[i][j] = 'O';
                    } else {
                        mnovo[i][j] = '.';
                    }
                } else {
                    if (mvivos[i][j] == 3) {
                        mnovo[i][j] = 'O';
                    } else {
                        mnovo[i][j] = '.';
                    }
                }
            }
        }
    }

    void imprimir() {
        for (int i=0; i<lins; i++) {
            for (int j=0; j<cols; j++) {
                System.out.print(m[i][j]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int lins = in.nextInt();
        int cols = in.nextInt();
        int iteracoes = in.nextInt();
        JogoVidinha s = new JogoVidinha(lins,cols);
        s.ler(in);
        for (int i=0; i<iteracoes; i++) {
            s.contarvizinhos();
            s.novotabuleiro();
            
            char[][] temp = s.m;
            s.m = s.mnovo;
            s.mnovo = temp;
        }
        s.imprimir();
    }
}