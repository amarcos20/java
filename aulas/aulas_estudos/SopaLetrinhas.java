import java.util.Scanner;

public class SopaLetrinhas{

    private int lins; //Variável com o n.º de linhas
    private int cols; //Variável com o n.º de colunas
    private char[][] m; //Matriz que vai armazenar as letras do input
    private char[][] mfinal; //Matriz final que vai depender da matriz 'm' e da matriz booleana 'marcado'
    private boolean[][] marcado; //Matriz booleana que guardar 'true' se uma letra do input for de uma das palavras

    //Construtor
    SopaLetrinhas(int lins, int cols) {
        this.lins = lins;
        this.cols = cols;
        m = new char[lins][cols];
        mfinal = new char[lins][cols];
        marcado = new boolean[lins][cols];
    }

    //Método que lê o input. Lê apenas a sopa de letras
    void ler(Scanner in) {
        for (int i=0; i<lins; i++) {        //Para cada linha...
            String linha = in.next();       //O scanner lê a linha toda...
            for (int j=0; j<cols; j++) {    //Para cada coluna...
                m[i][j] = linha.charAt(j);  //Preenche a matriz com a posição exata da letra na sopa de letras
            }

        }
    }



    //Método que dá as condições para dar certo (Como se fosse uma espécie de regra)
    void verificar(int y, int x, int incy, int incx, String palavra) {
        int len = palavra.length();
        for (int i = 0, yy = y, xx = x; i < len; i++, yy += incy, xx += incx) {
            if (yy < 0 || yy >= lins || xx < 0 || xx >= cols) return;   //Se estiver fora do tabuleiro, dá return
            if (m[yy][xx] != palavra.charAt(i)) return;                 //Se a letra for diferent, dá return
        }
        for (int i = 0, yy = y, xx = x; i < len; i++, yy += incy, xx += incx) {
            marcado[yy][xx] = true;     //Após excluir os outros casos, esta será uma opção correta. A matriz 'marcado' vai guardar nessa posição como 'true'
        }
    }

    //Método que verifica em que caso dá certo (Como se fosse a aplicação da regra)
    void procurarPalavra(String palavra) {
        for (int i = 0; i < lins; i++) {                        //Para cada linha...
            for (int j = 0; j < cols; j++) {                    //Para cada coluna...
                if (m[i][j] == palavra.charAt(0)) {       //Se a letra da sopa for igual à primeira letra da palavra...
                    verificar(i, j, 0, 1, palavra);   //Verifica na horziontal(esquerda para direita)
                    verificar(i, j, 0, -1, palavra);       //Verifica na horziontal(direita para esquerda)
                    verificar(i, j, 1, 0, palavra);   //Verifica na vertical(cima para baixo)
                    verificar(i, j, -1, 0, palavra);       //Verifica na vertical(baixo para cima)
                }
            }
        }
    }

    //Método que constrói a matriz que será o output
    void matrizresultado() {
        for (int i=0; i<lins; i++) {          //Para cada linha...
            for (int j=0; j<cols;j++) {       //Para cada coluna...
                if (marcado[i][j])            //Se a matriz tiver nessa posição 'true'...
                    mfinal[i][j] = m[i][j];   //A matriz 'mfinal' terá a mesma letra qeu a primeira matriz 'm'
                else                          //Caso contrário (caso não tenha nada)...
                    mfinal[i][j] = '.';       //Preenche a matriz 'mfinal' nessa posição com '.'
            }
        }
    }

    //Métod que imprime a matriz que será o output
    void imprimirMatrizFinal() {
        for (int i = 0; i < lins; i++) {        //Divide em linha
            for (int j = 0; j < cols; j++) {    
                System.out.print(mfinal[i][j]); //Imprime cada coluna
            }
            System.out.println(); //No final de cada ciclo, dá 'enter' para mudar de linha
        }
    }


    //Método **MAIN**
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);    //Criar o scanner
        int caso = 1;   //Variável que será utilizada para representar o número do input

        while(in.hasNextInt()) {    //Enquanto existir mais um número inteiro para ler no input, continua o loop. Permite ler vários inputs seguidos, mas que pare caso eles terminem
            int lins = in.nextInt();    //Primeiro valor = n.º de linhas
            int cols = in.nextInt();    //Segundo valor = n.º de colunas
            if (lins == 0 && cols == 0) return; //Se o n.º de linhas e colunas for 0, acaba com o ciclo while
            SopaLetrinhas s = new SopaLetrinhas(lins, cols);    //Aplicar o construtor
            s.ler(in);  //Ler a sopa de letras
            int N = in.nextInt();   //Terceiro valor = n.º de palavras na sopa de letras

            String[] palavras = new String[N];  //Criar um array de string's (palavras) para armazenar as palavras presentes na sopa
            for (int i=0; i<N; i++) {
                palavras[i] = in.next(); //Adiciona as palavras ao array
            }
            for (int i = 0; i < N; i++) {
                s.procurarPalavra(palavras[i]); //Aplica a procura da palavra, procurando uma palavra nova a cada ciclo
            }
            s.matrizresultado(); //Cria a matriz que será utilizada como output
            System.out.println("Input #" + caso);
            s.imprimirMatrizFinal();    //Imprime a matriz que será utilizada como output

            caso++; //Incrementação da variável 'caso' para ser utilizada, caso existam outros casos, noutros inputs
        }
    }
}