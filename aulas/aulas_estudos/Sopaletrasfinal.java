import java.util.*;
public class Sopaletrasfinal{
    private int lins;
    private int cols; 
    private char[][] tabuleiro; 
    private char[][] tabuleiro_final; 
    private boolean[][] tabuleiro_marcado;

    Sopaletrasfinal(int lins, int cols ){
        this.lins = lins;
        this.cols = cols;
        this.tabuleiro = new char[lins][cols];
        this.tabuleiro_final = new char[lins][cols];
        this.tabuleiro_marcado = new boolean[lins][cols];
    }
    void Ler(Scanner in){
        for (int i=0;i<lins;i++){
            String linha = in.next(); 
            for(int j=0;j<cols;j++){
                tabuleiro[i][j] = linha.charAt(j);
            }
        }
    }
    void verificar(int linhaInicial, int colunaIncial, int incrementoLinha, int incrementoColuna, String palavra){
        int tamanhoPalavra = palavra.length();
        int linhaAtual = linhaInicial;
        int colunaAtual = colunaIncial;
        for(int i=0;i<tamanhoPalavra;i++){
        if(linhaAtual<0 || colunaAtual <0 || linhaAtual>=lins || colunaAtual>=cols){return;}
        
        if(tabuleiro[linhaAtual][colunaAtual] != palavra.charAt(i)){return;}
        linhaAtual+=incrementoLinha;
        colunaAtual+=incrementoColuna;
    }
    linhaAtual = linhaInicial;
    colunaAtual = colunaIncial;
    for(int i=0;i < tamanhoPalavra;i++){
        tabuleiro_marcado[linhaAtual][colunaAtual] = true;
        linhaAtual+=incrementoLinha;
        colunaAtual+=incrementoColuna;

        }
    }
    void procurarPalavra(String palavra){
        for(int linha=0;linha<lins;linha++){
            for(int coluna=0;coluna<cols;coluna++){
                if (tabuleiro[linha][coluna]==(palavra.charAt(0))){
                    verificar(linha,coluna,0,1,palavra);
                    verificar(linha,coluna,0,-1,palavra);
                    verificar(linha,coluna,1,0,palavra);
                    verificar(linha,coluna,-1,0,palavra);
                }
            }
        }
    }

    void resultado(){
        for(int linha=0;linha<lins;linha++){
            for(int coluna=0;coluna<cols;coluna++){
                if(tabuleiro_marcado[linha][coluna]){
                    tabuleiro_final[linha][coluna]=tabuleiro[linha][coluna];
                }
                else{tabuleiro_final[linha][coluna]='.';}
            
            }}
    }
    void imprimirResultado() {
        for (int i = 0; i < lins; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(tabuleiro_final[i][j]); // Imprime cada letra/ponto.
            }
            System.out.println(); // No final da linha, salta para a linha seguinte.
        }
    }




    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int casoDeTeste = 1;
        while(in.hasNextInt()){
            int linhas = in.nextInt();    
            int colunas = in.nextInt();
            if (linhas == 0 && colunas == 0) break; 
            Sopaletrasfinal jogo = new Sopaletrasfinal(linhas,colunas);
            jogo.Ler(in); // Lê as letras do tabuleiro para a matriz
            int numPalavras = in.nextInt();
            String[] listaPalavras = new String[numPalavras];
            for (int i = 0; i < numPalavras; i++) {
                listaPalavras[i] = in.next(); // Lê e armazena cada palavra.
            }
            for (int i = 0; i < numPalavras; i++) {
                jogo.procurarPalavra(listaPalavras[i]); // Procura cada palavra no tabuleiro.
            }
            jogo.resultado();
            System.out.println("\nResultado do Input #" + casoDeTeste + ":");
            jogo.imprimirResultado();    

            casoDeTeste++; 


        }
        in.close();
    }

}