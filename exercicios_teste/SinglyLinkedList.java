import java.util.*;
public class SinglyLinkedList<T> {
   private Node<T> first;    // Primeiro no da lista
   private int size;         // Tamanho da lista

   // Construtor (cria lista vazia)
   public SinglyLinkedList() {
      first = null;
      size = 0;
   }

   // Retorna o tamanho da lista
   public int size() {
      return size;
   }

   // Devolve true se a lista estiver vazia ou falso caso contrario
   public boolean isEmpty() {
      return (size == 0);
   }
   
   // Adiciona v ao inicio da lista
   public void addFirst(T v) {

      Node<T> newNode = new Node<T>(v, first); 
      first = newNode;
      size++;
   }

   // Adiciona v ao final da lista
   public void addLast(T v) {
      Node<T> newNode = new Node<T>(v, null); 
      if (isEmpty()) {
         first = newNode;
      } else {
         Node<T> cur = first;
         while (cur.getNext() != null)
            cur = cur.getNext();
         cur.setNext(newNode);         
      }
      size++;
   }

   // Retorna o primeiro valor da lista (ou null se a lista for vazia)
   public T getFirst() {
      if (isEmpty()) return null;
      return first.getValue();
   }

   // Retorna o ultimo valor da lista (ou null se a lista for vazia)
   public T getLast() {
      if (isEmpty()) return null;
      Node<T> cur = first;
      while (cur.getNext() != null)
         cur = cur.getNext();
      return cur.getValue();      
   }

   // Remove o primeiro elemento da lista (se for vazia nao faz nada)
   public void removeFirst() {
      if (isEmpty()) return;
      first = first.getNext();
      size--;
   }

   // Remove o ultimo elemento da lista (se for vazia nao faz nada)
   public void removeLast() {
      if (isEmpty()) return;
      if (size == 1) {
         first = null;
      } else {
         Node<T> cur = first;
         for (int i=0; i<size-2; i++)
            cur = cur.getNext();
         cur.setNext(cur.getNext().getNext());
      }
      size--;
   }
   
   // Converte a lista para uma String
   public String toString() {
      String str = "{";      
      Node<T> cur = first;
      while (cur != null) {
         str += cur.getValue();
         cur = cur.getNext();
         if (cur != null) str += ",";                     
      }      
      str += "}";
      return str;
   }

   public T get(int pos){
      if(isEmpty() || pos>=size || pos<0){
         return null;
      }
      if(pos==0){
         return getFirst();
      }
      if(pos==size-1){
         return getLast();
      }
      Node<T> cur = first;
      int k=0;
      while(k<pos){
         cur = cur.getNext();
         k++;
      }
      return cur.getValue();
   }

   public SinglyLinkedList<T> reverse(){
        // Usa addFirst na nova lista para inverter a ordem
        SinglyLinkedList<T> reversedList = new SinglyLinkedList<>();
        Node<T> cur = first;
        while (cur != null){
            reversedList.addFirst(cur.getValue());
            cur = cur.getNext();
        }
        return reversedList;
   }
   
   public SinglyLinkedList cut(int a, int b){
      SinglyLinkedList<T> nova = new SinglyLinkedList<>();
      Node<T> cur = first;
      for(int i=0;i<a;i++){
         cur = cur.getNext();
      }
      for(int i=a;i<b+1;i++){
         nova.addLast(cur.getValue());
         cur = cur.getNext();
      }
      return nova;

   }
   public void shift(int k){
     if (isEmpty()) return;
     int i=0;
     while(i<k){
     addFirst(getLast()); 
     removeLast();
     i++;
     }
   }
   public void duplicate(int pos){
      Node<T> cur = first;
      int i=0;
      if (isEmpty() || pos < 0 || pos >= size) {
        return; 
      }
      while(i<pos){
         cur = cur.getNext();
         i++;
      }
      Node<T> newNode = new Node<T>(cur.getValue(), cur.getNext());
      cur.setNext(newNode);
      size++;
   }
}

   
   
