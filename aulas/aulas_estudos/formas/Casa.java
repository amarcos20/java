import java.util.Arrays;

public class Casa {
    private char[][] matriz;
    private final int size_quadrado;
    private final int size_triangulo; // Altura do telhado
    private final int size_largura;   // Largura da matriz (definida pelo triângulo)
    private final int size_altura;    // Altura total da matriz

    // Construtor
    Casa(int largura_base) {
        // Largura do Quadrado (Base)
        if (largura_base < 3) largura_base = 3; 
        this.size_quadrado = largura_base;

        // Altura do Triângulo: Determina-se pela metade da largura do quadrado (para ser proporcional)
        this.size_triangulo = (largura_base + 1) / 2; 

        // Largura da Matriz: A largura do triângulo centrado deve ser no mínimo 'largura_base'.
        // Vamos definir a largura total como um número ímpar para garantir um centro único.
        // Se size_quadrado for par, a matriz será ímpar (para centrar o triângulo).
        this.size_largura = largura_base + 2; 
        
        // Altura total = Altura do telhado + Altura do quadrado
        this.size_altura = size_triangulo + size_quadrado;

        // Inicializa a matriz e preenche com espaços
        this.matriz = new char[size_altura][this.size_largura];
        for (char[] row : this.matriz) {
            Arrays.fill(row, ' ');
        }
    }

    private void Triangulo() {
        int new_size = size_largura +2;
        int middle_largura = new_size / 2; // Centro da largura total da matriz
        
        // Loop pelas linhas do telhado (0 a size_triangulo-1)
        for (int i = 0; i < size_triangulo; i++) {
            // O número de asteriscos nesta linha (1, 3, 5, ...)
            int numAsteriscos = 2 * i + 1;
            
            // O número de espaços em branco antes dos asteriscos
            int numEspacos = middle_largura - i;

            // Loop para preencher as colunas
            for (int j = 0; j < new_size; j++) {
                
                // Os asteriscos começam na coluna 'numEspacos'
                int inicioAsteriscos = numEspacos;
                // E terminam na coluna 'numEspacos + numAsteriscos' (exclusivo)
                int fimAsteriscos = numEspacos + numAsteriscos;

                if (j >= inicioAsteriscos && j < fimAsteriscos) {
                    matriz[i][j] = '*';
                }
            }
        }
    } 
      
    // Desenha a base (quadrado)
    private void Quadrado() {
        // Calcula o offset para centralizar o quadrado dentro da largura da matriz.
        // Se size_largura=11 e size_quadrado=9, o offset é (11-9)/2 = 1.
        int offset_horizontal = (size_largura+2  - size_quadrado) / 2;
        
        // O quadrado começa na linha imediatamente a seguir ao triângulo
        int linha_inicio_quadrado = size_triangulo; 
        
        // i é a linha do quadrado (0 a size_quadrado-1)
        for (int i = 0; i < size_quadrado; i++) {
            int linha_matriz = linha_inicio_quadrado + i;

            // j é a coluna do quadrado (0 a size_quadrado-1)
            for (int j = 0; j < size_quadrado; j++) {
                // A coluna da matriz é 'offset' + 'j'
                int coluna_matriz = offset_horizontal + j;

                // Desenha apenas o contorno com '.'
                if (i == 0 || i == size_quadrado - 1 || j == 0 || j == size_quadrado - 1) {
                    this.matriz[linha_matriz][coluna_matriz] = '.';
                } else {
                    // Preenche o interior do quadrado (janela ou vazio)
                    this.matriz[linha_matriz][coluna_matriz] = ' ';
                }
            }
        }
    }
    
    // Método público para construir e desenhar as peças
    public void construir_casa() {
        Triangulo(); 
        Quadrado();
    }


    void printit() {
        for (int i = 0; i < size_altura; i++) {
            for (int j = 0; j < size_largura; j++) {
                System.out.print(matriz[i][j]);
            }
            System.out.println();
        }
    }
    
    // Exemplo de como usar:
    public static void main(String[] args) {
        // Tamanhos ímpares (ex: 9) e pares (ex: 10) devem agora funcionar bem.
        Casa casa = new Casa(11); 
        casa.construir_casa();
        casa.printit();
    }
}