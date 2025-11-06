public class TestSinglyLinkedList {
   public static void main(String[] args) {

    //   // Criacao de lista de inteiros
    //   SinglyLinkedList<Integer> list = new SinglyLinkedList<Integer>();

    //   // Escrevendo lista (no inicio esta vazia)
    //   System.out.println(list);

    //   // Verificando se esta vazia
    //   System.out.println("isEmpty? " + list.isEmpty());     
      
    //   // Adicionando numeros de 1 a 5 ao final da lista
    //   for (int i=1; i<=5; i++)
    //      list.addLast(i);
    //   System.out.println(list);

    //   // Adicionando numeros de 6 a 10 ao inicio da lista
    //   for (int i=6; i<=10; i++)
    //      list.addFirst(i);
    //   System.out.println(list);

    //   // Verificando o tamanho da lista
    //   System.out.println("size = " + list.size());

    //   // Retirando o primeiro elemento
    //   list.removeFirst();
    //   System.out.println(list);

    //   // Retirando o ultimo elemento
    //   list.removeLast();
    //   System.out.println(list);

    //   // Verificando se esta vazia
    //   System.out.println("isEmpty? " + list.isEmpty());

    //   // Escreve o primeiro e ultimo elementos
    //   System.out.println("getFirst() = " + list.getFirst());
    //   System.out.println("getLast() = " + list.getLast());
    //   // Testando o método get(pos)
    //   System.out.println("Elemento na posição 0: " + list.get(0));
    //   System.out.println("Elemento na posição 3: " + list.get(3));
    //   System.out.println("Elemento na última posição: " + list.get(list.size() - 1));
    //   System.out.println("Elemento fora dos limites (pos 100): " + list.get(100));
    //   System.out.println(list);
    //   System.out.println("list = " + list);
        int[] testPositions = {0, 1, 2, 3, 4, 5, -1, 6, -2};
       for (int pos : testPositions) {
            SinglyLinkedList<Integer> list = new SinglyLinkedList<>();
            list.addLast(2);
            list.addLast(4);
            list.addLast(6);
            list.addLast(8);
            list.addLast(10);

             System.out.println("Original: " + list);

            // Copiar lista
            SinglyLinkedList<Integer> copia = list.copy();
            System.out.println("Cópia: " + copia);
            System.out.println(list.count(2)); // Saída: 3
            System.out.println(list.count(4)); // Saída: 1
            System.out.println(list.count(6)); // Saída: 0
    }
}
}
    

 