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
    if(isEmpty() || pos<0 || pos>=size){
        return null;
        }
    Node<T> cur = first;
    int k=0;
    if(pos==0 && first.getNext() !=null){
        return first.getValue();
        }
    while(k<pos){
        if(cur.getNext()==null){break;}
        cur = cur.getNext();
        k++;
    }
    return cur.getValue();
   }


    public T remove(int pos){
    if(isEmpty() || pos<0 || pos>=size){
            return null;
        }

    Node<T> cur = first;
    int k=0;
    T remove;
    if(pos==0){
        if(first.getNext() !=null) {
            remove = first.getValue();
            first = first.getNext();
            size--;
        }
    }
    else if(pos==1){
        if(first.getNext().getNext() !=null) {
            remove = first.getNext().getValue();
            first.getNext().setNext(first.getNext().getNext());
            size--;
        }

    }
    else{
        while(k<pos-2){
        if(cur.getNext()==null){break;}
        cur = cur.getNext();
        k++;
            }
        remove = cur.getNext().getValue();
        if(cur.getNext().getNext() != null){
        cur.setNext(cur.getNext().getNext());
        }
        size--;
        }
    return remove;
    }
}