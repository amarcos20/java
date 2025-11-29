import java.util.Scanner;

public class LibBTree {
   public static BTree<Integer> readIntTree(Scanner in) {
      BTree<Integer> t = new BTree<Integer>();
      t.setRoot(readIntNode(in));
      return t;
   }
   
   private static BTNode<Integer> readIntNode(Scanner in) {
      // 1. VERIFICAÇÃO DE SEGURANÇA: Se não há mais input,
      //    devolve null (assumindo que o input terminou onde deveria)
      if (!in.hasNext()) {
         return null; 
      }
      
      // 2. Tenta ler o próximo token
      String s = in.next();
      
      // 3. Verifica se é o marcador de Nó Nulo
      if (s.equals("N")) {
         return null;
      }
      
      // 4. Caso contrário, lê o valor e continua a recursão
      try {
          Integer value = Integer.parseInt(s);
          BTNode<Integer> left = readIntNode(in);
          BTNode<Integer> right = readIntNode(in);
          return new BTNode<Integer>(value, left, right);
      } catch (NumberFormatException e) {
           // Opcional: Adicionar tratamento de erro para tokens que não são 'N' nem números
           System.err.println("Erro de formato: esperado um número ou 'N', encontrado: " + s);
           throw e; 
      }
   }
}
