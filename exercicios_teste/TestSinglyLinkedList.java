import java.util.*;
public class TestSinglyLinkedList {
   public static void main(String[] args) {

      // // Criacao de lista de inteiros
      // SinglyLinkedList<Integer> list = new SinglyLinkedList<Integer>();

      // // Escrevendo lista (no inicio esta vazia)
      // System.out.println(list);

      // // Verificando se esta vazia
      // System.out.println("isEmpty? " + list.isEmpty());     
      
      // // Adicionando numeros de 1 a 5 ao final da lista
      // for (int i=1; i<=5; i++)
      //    list.addLast(i);
      // System.out.println(list);

      // // Adicionando numeros de 6 a 10 ao inicio da lista
      // for (int i=6; i<=10; i++)
      //    list.addFirst(i);
      // System.out.println(list);

      // // Verificando o tamanho da lista
      // System.out.println("size = " + list.size());

      // // Retirando o primeiro elemento
      // list.removeFirst();
      // System.out.println(list);

      // Retirando o ultimo elemento
      // list.removeLast();
      // System.out.println(list);
      SinglyLinkedList<Integer> lista =  new SinglyLinkedList<>();
      lista.addFirst(2);
      lista.addFirst(4);
      lista.addFirst(6);
      lista.addFirst(8);
      lista.addFirst(10);
      System.out.println(lista.toString());
      System.out.println(lista.cut(0,2).toString());
      lista.shift(2);
      System.out.println(lista.toString());
      lista.duplicate(0);
      System.out.print(lista.toString());






   }
}