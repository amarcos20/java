public class ED212{
    private static int sumLevels(BTNode<Integer> n){
        if(n==null){return 0;}
        int sum = n.getLeft() + n.getRight()
        return sumLevels()
    }
    public static int[] sumLevels(BTree<Integer> t) {

    }
}


public class ED212 {

    /**
     * Devolve um array contendo a soma dos nós de cada nível da árvore binária.
     * @param t A árvore binária de inteiros.
     * @return Um array int[] com as somas, da raiz (nível 0) até ao último nível.
     */
    public static int[] sumLevels(BTree<Integer> t) {
        
        // 1. Caso Base: Se a árvore ou a raiz for nula, devolve um array vazio.
        if (t == null || t.getRoot() == null) {
            return new int[0];
        }

        // Lista dinâmica para armazenar as somas de cada nível.
        List<Integer> sums = new ArrayList<>();
        
        // Fila (Queue) para a travessia por Largura (BFS).
        Queue<BTNode<Integer>> queue = new LinkedList<>();
        queue.add(t.getRoot()); // Começa com a raiz (Nível 0).

        // 2. Travessia Nível por Nível
        while (!queue.isEmpty()) {
            
            // O tamanho da fila neste ponto é o número exato de nós no nível atual.
            int levelSize = queue.size();
            int currentLevelSum = 0;

            // Itera APENAS sobre os nós do nível atual
            for (int i = 0; i < levelSize; i++) {
                
                // a) Retira o nó do nível atual
                BTNode<Integer> current = queue.poll();
                
                // b) Soma o valor do nó
                currentLevelSum += current.getValue(); 

                // c) Adiciona os filhos à fila, que serão o próximo nível a ser processado
                if (current.getLeft() != null) {
                    queue.add(current.getLeft());
                }
                if (current.getRight() != null) {
                    queue.add(current.getRight());
                }
            }
            
            // 3. Regista a soma do nível atual
            sums.add(currentLevelSum);
        }

        // 4. Converte a Lista de Somas num Array int[]
        int[] result = new int[sums.size()];
        for (int i = 0; i < sums.size(); i++) {
            result[i] = sums.get(i);
        }

        return result;
    }
}