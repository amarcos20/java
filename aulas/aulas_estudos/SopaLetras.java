
import java.util.Scanner;

/**
 * Classe principal para resolver o problema da Sopa de Letras.
 * O objetivo é encontrar palavras numa matriz de letras e marcar as letras que pertencem às palavras.
 */
public class SopaLetras {

    // --- VARIÁVEIS DE ESTADO DO TABULEIRO ---
    private int numeroLinhas; // O número total de linhas no tabuleiro.
    private int numeroColunas; // O número total de colunas no tabuleiro.
    private char[][] tabuleiro; // A matriz original com todas as letras da sopa.
    
    // Matriz booleana CHAVE: Guarda 'true' se a letra naquela posição
    // fizer parte de alguma palavra encontrada. Inicialmente, tudo é 'false'.
    private boolean[][] letraMarcada; 
    
    // A matriz final que será impressa: contém as letras marcadas e '.' nas restantes.
    private char[][] tabuleiroFinal; 

    // --- CONSTRUTOR ---
    /**
     * Inicializa a sopa de letras com as dimensões especificadas.
     */
    SopaLetras(int linhas, int colunas) {
        this.numeroLinhas = linhas;
        this.numeroColunas = colunas;
        
        // Alocar espaço para as matrizes
        tabuleiro = new char[linhas][colunas];
        tabuleiroFinal = new char[linhas][colunas];
        letraMarcada = new boolean[linhas][colunas]; 
    }

    // --- MÉTODOS DE INPUT ---
    
    /**
     * Lê as letras do input e preenche a matriz 'tabuleiro'.
     */
    void lerTabuleiro(Scanner leitor) {
        System.out.println("A ler as " + numeroLinhas + " linhas do tabuleiro...");
        for (int i = 0; i < numeroLinhas; i++) { // Para cada linha...
            String linha = leitor.next();        // O scanner lê a linha completa (ex: "ABCDE").
            for (int j = 0; j < numeroColunas; j++) { // Para cada coluna...
                tabuleiro[i][j] = linha.charAt(j); // Coloca o caracter exato na matriz.
            }
        }
    }


    // --- MÉTODOS DE PROCURA E MARCAÇÃO ---
    
    /**
     * Tenta verificar se uma palavra existe a partir de uma posição inicial e numa direção específica.
     * * @param linhaInicial Linha onde começa a palavra.
     * @param colunaInicial Coluna onde começa a palavra.
     * @param incrementoLinha O "passo" a dar na vertical (ex: 1 para baixo, -1 para cima).
     * @param incrementoColuna O "passo" a dar na horizontal (ex: 1 para a direita, -1 para a esquerda).
     * @param palavra A palavra que está a ser procurada.
     */
    void tentarVerificarCaminho(int linhaInicial, int colunaInicial, int incrementoLinha, int incrementoColuna, String palavra) {
        int tamanhoPalavra = palavra.length();
        
        // PRIMEIRA FASE: APENAS VERIFICA SE A PALAVRA ESTÁ LÁ.
        
        int linhaAtual = linhaInicial;
        int colunaAtual = colunaInicial;

        for (int i = 0; i < tamanhoPalavra; i++) {
            
            // 1. Verificar se a posição atual está DENTRO dos limites do tabuleiro.
            if (linhaAtual < 0 || linhaAtual >= numeroLinhas || colunaAtual < 0 || colunaAtual >= numeroColunas) {
                return; // Se saiu do tabuleiro, a palavra não pode estar aqui. Desistimos.
            }
            
            // 2. Verificar se a letra no tabuleiro CORRESPONDE à letra da palavra.
            if (tabuleiro[linhaAtual][colunaAtual] != palavra.charAt(i)) {
                return; // Se a letra for diferente, a palavra não está aqui. Desistimos.
            }

            // Mover para a próxima posição (dando o passo na direção definida)
            linhaAtual += incrementoLinha;
            colunaAtual += incrementoColuna;
        }

        // Se o código chegou até aqui, significa que a palavra FOI encontrada com sucesso!

        // SEGUNDA FASE: MARCAR AS LETRAS DA PALAVRA NA MATRIZ 'letraMarcada'.
        
        // Voltamos à posição inicial para percorrermos e marcarmos o caminho.
        linhaAtual = linhaInicial;
        colunaAtual = colunaInicial;
        
        for (int i = 0; i < tamanhoPalavra; i++) {
            // Sabemos que esta posição é válida e corresponde a uma letra da palavra.
            letraMarcada[linhaAtual][colunaAtual] = true;
            
            // Mover para a próxima posição
            linhaAtual += incrementoLinha;
            colunaAtual += incrementoColuna;
        }
    }

    /**
     * Procura uma palavra em todas as posições e em todas as direções no tabuleiro.
     * Aplica o método 'tentarVerificarCaminho' a todos os casos possíveis.
     */
    void procurarPalavra(String palavra) {
        System.out.println("  -> A procurar a palavra: " + palavra);
        
        for (int linha = 0; linha < numeroLinhas; linha++) { // Para cada linha...
            for (int coluna = 0; coluna < numeroColunas; coluna++) { // Para cada coluna...
                
                // Otimização: Só verificamos as direções se a primeira letra coincidir.
                if (tabuleiro[linha][coluna] == palavra.charAt(0)) {
                    
                    // Se a primeira letra coincide, testamos todas as direções possíveis a partir daqui:
                    
                    // 1. Horizontal (para a direita: inc = (0, 1))
                    tentarVerificarCaminho(linha, coluna, 0, 1, palavra);
                    
                    // 2. Horizontal (para a esquerda: inc = (0, -1))
                    tentarVerificarCaminho(linha, coluna, 0, -1, palavra);
                    
                    // 3. Vertical (para baixo: inc = (1, 0))
                    tentarVerificarCaminho(linha, coluna, 1, 0, palavra);
                    
                    // 4. Vertical (para cima: inc = (-1, 0))
                    tentarVerificarCaminho(linha, coluna, -1, 0, palavra);
                    
                    // (Poderiam ser adicionadas mais 4 direções para as diagonais)
                }
            }
        }
    }
    
    
    // --- MÉTODOS DE OUTPUT ---

    /**
     * Prepara a matriz final ('tabuleiroFinal') com base nas marcações ('letraMarcada').
     * Copia a letra original se estiver marcada, ou coloca um '.' se não estiver.
     */
    void construirResultado() {
        for (int i = 0; i < numeroLinhas; i++) {
            for (int j = 0; j < numeroColunas; j++) {
                if (letraMarcada[i][j]) {
                    // Se a posição está marcada como 'true', copia a letra original.
                    tabuleiroFinal[i][j] = tabuleiro[i][j];
                } else {
                    // Caso contrário, coloca o ponto para indicar que não pertence a nenhuma palavra.
                    tabuleiroFinal[i][j] = '.';
                }
            }
        }
    }

    /**
     * Imprime a matriz final, linha por linha, para o output.
     */
    void imprimirResultado() {
        for (int i = 0; i < numeroLinhas; i++) {
            for (int j = 0; j < numeroColunas; j++) {
                System.out.print(tabuleiroFinal[i][j]); // Imprime cada letra/ponto.
            }
            System.out.println(); // No final da linha, salta para a linha seguinte.
        }
    }


    // --- MÉTODO PRINCIPAL (MAIN) ---
    
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in); // Cria o objeto para ler o input.
        int casoDeTeste = 1; 

        // O loop 'while' permite que o programa resolva vários casos de teste seguidos
        // até que não haja mais números inteiros para ler (ou o input termine).
        while(leitor.hasNextInt()) { 
            
            // 1. Leitura das dimensões
            int linhas = leitor.nextInt();    
            int colunas = leitor.nextInt();
            
            // Condição de paragem (típica em problemas de programação competitiva)
            if (linhas == 0 && colunas == 0) break; 
            
            // 2. Preparação do caso
            SopaLetras sopa = new SopaLetras(linhas, colunas); // Cria o objeto SopaDeLetras
            sopa.lerTabuleiro(leitor); // Lê as letras do tabuleiro para a matriz
            
            // 3. Leitura das palavras a procurar
            int numPalavras = leitor.nextInt();   
            System.out.println("\n--- Input #" + casoDeTeste + " (" + linhas + "x" + colunas + " Tabuleiro) ---");
            System.out.println("A procurar " + numPalavras + " palavras...");

            String[] listaPalavras = new String[numPalavras];
            for (int i = 0; i < numPalavras; i++) {
                listaPalavras[i] = leitor.next(); // Lê e armazena cada palavra.
            }
            
            // 4. Execução da procura
            for (int i = 0; i < numPalavras; i++) {
                sopa.procurarPalavra(listaPalavras[i]); // Procura cada palavra no tabuleiro.
            }
            
            // 5. Geração e Impressão do resultado
            sopa.construirResultado();
            System.out.println("\nResultado do Input #" + casoDeTeste + ":");
            sopa.imprimirResultado();    

            casoDeTeste++; // Prepara para o próximo caso de teste.
        }
        leitor.close(); // Boa prática: fechar o Scanner no final.
    }
}