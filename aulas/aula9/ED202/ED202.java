import java.util.Scanner;
import java.text.DecimalFormat; // Para formatar o output com 2 casas decimais

public class ED202 {
   
    // Variáveis globais (acessíveis a partir da função recursiva)
    static double minDistance; 
    static double[][] distancias; 
    static int N; 

    /**
     * Método de inicialização. Começa a pesquisa.
     * @param numLocais O número total de locais.
     */
    static void findShortestPath(int numLocais) {
        // O caminho mais curto começa no "infinito" (um valor muito grande)
        minDistance = Double.MAX_VALUE; 
        
        // O Aniceto parte e volta ao Local 0 (SaoBento).
        // Não é necessário permutar o Local 0, apenas os N-1 locais restantes.
        // O array 'perm' irá guardar a ordem dos *índices* dos N-1 locais a visitar.
        int[] perm = new int[N - 1]; 
        
        // Array de booleanos para rastrear quais locais (de 1 a N-1) já foram usados.
        // O Local 0 (S. Bento) nunca é marcado como usado aqui, pois é fixo no início e fim.
        boolean[] used = new boolean[N]; // Usamos N para simplificar o mapeamento de índices
        
        // A geração de permutações começa no índice 0 do array 'perm'
        goTSP(0, perm, used); 
    }

    /**
     * Função recursiva para gerar e testar todas as permutações dos locais intermédios.
     * @param cur  Índice atual a preencher no array 'perm' (0 a N-2).
     * @param perm Array que armazena a permutação da ordem de visita (exclui o Local 0).
     * @param used Array de booleanos que marca quais locais (1 a N-1) já foram usados na permutação.
     */
    static void goTSP(int cur, int[] perm, boolean[] used) {
        
        if (cur == N - 1) {  
            // --- CASO BASE: Uma permutação completa dos N-1 locais foi formada ---
            
            double currentLength = 0.0;
            
            // 1. Início: Sair do Local 0 (SaoBento) para o primeiro local na permutação (perm[0])
            currentLength += distancias[0][perm[0]];
            
            // 2. Percurso Intermédio: De Local_i para Local_{i+1}
            for (int i = 0; i < N - 2; i++) {
                // A distância é entre o local na posição i e o local na posição i+1
                currentLength += distancias[perm[i]][perm[i+1]];
            }
            
            // 3. Regresso: Do último local (perm[N-2]) de volta ao Local 0 (SaoBento)
            currentLength += distancias[perm[N-2]][0];

            // 4. Avaliação
            if (currentLength < minDistance) {
                minDistance = currentLength; // Atualiza a distância mínima
            }
            
        } else { 
            // --- PASSO RECURSIVO: Tentar todos os locais não visitados ---

            // Tentar todos os locais disponíveis (índices 1 a N-1, pois o Local 0 é fixo)
            for (int i = 1; i < N; i++) { 
                
                if (!used[i]) { // Se o local 'i' ainda não foi visitado
                    
                    used[i] = true;         // Marcar o local 'i' como usado
                    perm[cur] = i;          // Colocar 'i' na posição 'cur' da permutação
                    
                    goTSP(cur + 1, perm, used); // Gerar o resto da permutação
                    
                    used[i] = false;        // Backtracking: Desmarcar 'i' para que possa ser usado noutras permutações
                }
            }
        }
    }   

    // -----------------------------------------------------------
   
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        
        // Leitura do número de locais (N)
        N = in.nextInt();
        
        // Leitura dos nomes (não são necessários para o cálculo, mas é bom consumir o input)
        for (int i = 0; i < N; i++) {
            in.next();
        }
        
        // Leitura da matriz de distâncias N x N
        distancias = new double[N][N];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                distancias[i][j] = in.nextDouble();
            }
        }
        
        // Iniciar a busca pelo percurso mais curto
        findShortestPath(N);
        
        // Formatar o output com 2 casas decimais
        DecimalFormat df = new DecimalFormat("0.00");
        System.out.println(df.format(minDistance).replace(',', '.'));
        
        in.close();
    }
}