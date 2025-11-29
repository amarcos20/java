public class TestSinglyLinkedList {
   public static void main(String[] args) {

      // Criacao de lista de inteiros
      SinglyLinkedList<Integer> list = new SinglyLinkedList<Integer>();

      // // Escrevendo lista (no inicio esta vazia)
      // System.out.println(list);

      // // Verificando se esta vazia
      // System.out.println("isEmpty? " + list.isEmpty());     
      
      // Adicionando numeros de 1 a 5 ao final da lista
      
      // System.out.println(list);

      // Adicionando numeros de 6 a 10 ao inicio da lista
      for (int i=2; i<=10; i+=2)
         list.addLast(i);
      // System.out.println(list);

      // // Verificando o tamanho da lista
      // System.out.println("size = " + list.size());

      // // Retirando o primeiro elemento
      // list.removeFirst();
      // System.out.println(list);

      // // Retirando o ultimo elemento
      // list.removeLast();
      // System.out.println(list);

      // // Verificando se esta vazia
      // System.out.println("isEmpty? " + list.isEmpty());

      // // Escreve o primeiro e ultimo elementos
      // System.out.println("getFirst() = " + list.getFirst());
      // System.out.println("getLast() = " + list.getLast());
      // System.out.println(list.get(0));
      // System.out.println(list.get(1));
      // System.out.println(list.get(2));
      // System.out.println(list.get(3));
      // System.out.println(list.get(4));
      // System.out.println(list.get(5));
      // System.out.println(list.get(6));
      // System.out.println(list.get(6));
      // System.out.println(list.get(7));
      // System.out.println(list.get(8));
      // System.out.println(list.get(9));
      // System.out.println("isEmpty? " + list.isEmpty());
      // SinglyLinkedList<Integer> nova = list.reverse();
      // System.out.println(nova.toString());
      // nova.duplicate(1);
      // System.out.println(nova.toString());
 
//       System.out.println(nova.size());
//       System.out.println(nova.count(9));
//       System.out.println(nova.count(8));
//       System.out.println(nova.count(7));
//       System.out.println(nova.count(6));
//       System.out.println(nova.count(1));
//       System.out.println(nova.count(10));
//       nova.removeAll(9);
//       System.out.println(nova);
//       System.out.println(nova.size());
         // System.out.println(list.toString());
         // int[] out = new int[3];
         // out[0] = 1;
         // out[1] = 1;
         // out[2] = 8;
         // for(int i=0;i<out.length;i++){
         //    list.remove(out[i]);  
         // }
         System.out.println(list.toString());
         System.out.println(list.size());
         list.duplicate();
         System.out.println(list.toString());
         System.out.println(list.size());
         list.removeAll(4);
         System.out.println(list.toString());
         System.out.println(list.size());
         SinglyLinkedList<Integer> a = list.cut(2,6);
         System.out.println(list.toString());
         list.shift(5);
         System.out.println(list.toString());
//       SinglyLinkedList<String> n = new SinglyLinkedList<>();
//       n.addLast("a");
//       n.addLast("b");
//       n.addLast("d");
//       n.addLast("a");
//       n.addLast("c");
//       SinglyLinkedList<String> a = new SinglyLinkedList<>();
//       a.addLast("a");
//       a.addLast("c");

//       System.out.println(n.toString());
//       // n.remove(n);
//       // SinglyLinkedList<String> C = n.cut(2,3);
//       // System.out.println(C.toString());
//       n.shift(3);
//       System.out.println(n.toString());



      








      
      

   }
}