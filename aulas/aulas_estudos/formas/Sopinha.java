import java.util.*;
public class Sopinha{
    private int lins;
    private int cols;
    private char[][] m;
    private boolean[][] m_marcado;
    private char[][] m_final;

    Sopinha(int lins, int cols){
        this.lins = lins;
        this.cols = cols;
        this.m = new char[lins][cols];
        this.m_final = new char[lins][cols];
        this.m_marcado = new boolean[lins][cols];
    }
    void read(Scanner in){
        for(int i=0;i<lins;i++){
            String linha = in.next(); 
            for(int j=0;j<cols;j++){
                m[i][j] = linha.charAt(j);
            }
        }
    }
    void verificar(int linhainicial, int colunainicial, int incrementoLinha, int incrementoColuna, String palavra){
        int size = palavra.length();
        int linhaAtual = linhainicial;
        int colunaAtual = colunainicial;
        for(int i=0;i<size;i++){
            if(linhaAtual<0 || colunaAtual <0 || linhaAtual > size || colunaAtual < size){
                return;
            }
            if(m[linhaAtual][colunaAtual] != palavra.charAt(i)){
                return;
            }
            linhaAtual+=incrementoLinha;
            colunaAtual+=incrementoColuna;
        }
        linhaAtual=linhainicial;
        colunaAtual = colunainicial;
        for(int i=0;i<size;i++){
            m_marcado[linhaAtual][colunaAtual] = true;
            linhaAtual+=incrementoLinha;
            colunaAtual+=incrementoColuna;
        }
    }
    void procurarPalavra(String palavra){
        for(int i=0;i<lins;i++){
            for(int j=0;j<cols;j++){
                if (m[i][j]==palavra.charAt(0)){
                    verificar(i,j,0,1,palavra);
                    verificar(i,j,0,-1,palavra);
                    verificar(i,j,1,0,palavra);
                    verificar(i,j,-1,0,palavra);
                }
            }
        }
    }
    void resultado(){
        for(int i=0;i<lins;i++){
            for(int j=0;j<cols;j++){
               if(m_marcado[i][j]==true){
                m_final[i][j]=m[i][j];
               }
               else{
                m_final[i][j]='.';
               }
            }
        }
    }
    void Imprime(){
        for(int i=0;i<lins;i++){
            for(int j=0;j<cols;j++){
                System.out.print(m_final[i][j]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int casoteste = 1;
        while(in.hasNextInt()){
        int lins = in.nextInt();
        int cols = in.nextInt();
        if(lins == 0 || cols == 0){break;}
        Sopinha jogo = new Sopinha(lins,cols);
        jogo.read(in);
        int numPalavras = in.nextInt();
        String[] listaPalavras = new String[numPalavras];
        for(int i=0;i<numPalavras;i++){
            listaPalavras[i]=in.next();
        }
        for (int i = 0; i < numPalavras; i++) {
                jogo.procurarPalavra(listaPalavras[i]);

    }
    jogo.resultado();
    System.out.print("teste" + casoteste);
    jogo.Imprime();
    casoteste++;
        }
        in.close();
    }
}
