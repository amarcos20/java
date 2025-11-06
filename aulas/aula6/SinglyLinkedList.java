import java.util.*;

public class SinglyLinkedList<T> {
   private Node<T> first;    // Primeiro no da lista
   private int size;         // Tamanho da lista

   // Construtor (cria lista vazia)
   SinglyLinkedList() {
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
         // Ciclo com for e uso de de size para mostrar alternativa ao while
         Node<T> cur = first;
         for (int i=0; i<size-2; i++)
            cur = cur.getNext();
         cur.setNext(cur.getNext().getNext());
      }
      size--;
   }
   
   public T get(int pos){
    if (isEmpty() || pos < 0 || pos > size) return null;
    Node<T> cur = first;
    int i=0;
        while (i<pos){
            cur = cur.getNext();
            i++;
        }
    return  (cur != null) ? cur.getValue() : null;
    }

    public T remove(int pos){
    if (isEmpty() || pos < 0 || pos >= size) return null;
        T removed;
        Node<T> cur = first;
        size--;
        T[] remover;
        if (pos==0){
            removed = first.getValue();
            first = first.getNext();
        }
        else {
            for(int i=0; i< pos-1;i++){
                cur = cur.getNext();
                }
                Node<T> toremove = cur.getNext();
                removed = toremove.getValue();
                cur.setNext(toremove.getNext());
            }
            
    return  removed;
    }
    public SinglyLinkedList<T> copy(){
        Node<T> onde = first;
        SinglyLinkedList<T> copia = new SinglyLinkedList<>();
        while(onde!= null){
            copia.addLast(onde.getValue());
            onde = onde.getNext();
        }
        return copia;
    }

    public void duplicate(){
        Node<T> onde = first;
        while(onde!= null){
            Node<T> duplicado = new Node<>(onde.getValue(), onde.getNext());
            onde.setNext(duplicado);
            onde = duplicado.getNext();
        }
        size*=2;
    }
    public int count(T value) {
        Node<T> onde = first;
        int contador=0;
        while (onde != null) {
            if (onde.getValue().equals(value)){
                contador++;
            }
            onde = onde.getNext();
        }
        return contador;
    }
    public void removeAll(T value) {
        while (first != null && first.getValue().equals(value)) {
        first = first.getNext();
        size--;
    }
        Node<T> onde = first;
        while (onde != null && onde.getNext()!=null) {
            if (onde.getNext().getValue().equals(value)){
                onde.setNext(onde.getNext().getNext());
                size--;
            }
            else {
            onde = onde.getNext();
        }
    }
    }





    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("{");
        Node<T> cur = first;
        while (cur != null) {
            sb.append(cur.getValue());
            if (cur.getNext() != null) sb.append(",");
            cur = cur.getNext();
        }
        sb.append("}");
        return sb.toString();
    }
}
