import java.util.Scanner;

public class ED201{
   
   // Duração máxima da viagem (lida do input)
   static int D;
   
   // Guarda a duração total da melhor playlist (o maior subconjunto com soma <= D)
   static int maxDuration; 

   /**
    * Método de inicialização. 
    * Começa o processo e passa os parâmetros iniciais para a função recursiva.
    * @param v Array com as durações das músicas disponíveis.
    */
   static void findBestPlaylist(int v[]) {
      // Reinicia a melhor duração para 0 antes de começar a pesquisa.
      maxDuration = 0; 
      
      // Array de booleanos para representar o subconjunto (inclui/não inclui a música)
      boolean used[] = new boolean[v.length];
      
      // Chamada à função recursiva. Começa na primeira música (índice 0).
      goSets(0, v, used); 
   }

   /**
    * Função recursiva para gerar e testar todos os subconjuntos.
    * * @param cur  Índice da música atual que estamos a considerar (incluir ou não).
    * @param v    Array com as durações das músicas.
    * @param used Array de booleanos (true se a música v[i] está na playlist, false caso contrário).
    */
   static void goSets(int cur, int v[], boolean used[]) {
      
      if (cur == v.length) {  
         // --- CASO BASE: Um subconjunto completo foi formado ---

         int currentSum = 0;
         
         // 1. Calcular a duração total deste subconjunto (playlist)
         for (int i = 0; i < v.length; i++) {
            if (used[i]) { // Se a música v[i] foi incluída
               currentSum += v[i];
            }
         }
         
         // 2. Avaliar este subconjunto
         // Condição: A soma não pode ultrapassar D E deve ser melhor (maior) que o máximo atual.
         if (currentSum <= D && currentSum > maxDuration) {
            maxDuration = currentSum; // Atualiza a melhor duração encontrada
         }
         
      } else {                  
         // --- PASSO RECURSIVO: Gerar os dois casos para a música atual ---
         
         // 1. INCLUIR o elemento v[cur] no subconjunto
         used[cur] = true;      
         goSets(cur + 1, v, used); // Passar para a próxima música
         
         // 2. NÃO INCLUIR o elemento v[cur] no subconjunto
         used[cur] = false;     
         goSets(cur + 1, v, used); // Passar para a próxima música
      }
   }

   // -----------------------------------------------------------
   
   public static void main(String[] args) {
      Scanner in = new Scanner(System.in);
      
      // Leitura da Duração Máxima (D) e do Número de Músicas (N)
      D = in.nextInt();
      int N = in.nextInt();
      
      // Leitura das durações das N músicas
      int[] musicDurations = new int[N];
      for (int i = 0; i < N; i++) {
         musicDurations[i] = in.nextInt();
      }
      
      // Encontra a melhor playlist usando a pesquisa exaustiva de subconjuntos
      findBestPlaylist(musicDurations);
      
      // Output: a duração total da melhor playlist
      System.out.println(maxDuration);
      
      in.close();
   }
}