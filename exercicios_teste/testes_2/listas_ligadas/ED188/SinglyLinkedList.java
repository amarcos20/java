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
   public T get(int pos) {
      if (isEmpty() || pos>=size || pos<0) return null;
      Node<T> cur = first;
      int k = 0;
      while (k<pos){
        if(cur.getNext()==null){break;}
         cur = cur.getNext();
         k++;
      }
        
      return cur.getValue();      
   }
   public T remove(int pos){
    if(isEmpty() || pos<0 || pos>=size){return null;}
    Node<T> toremove;
    if(pos==0){
        toremove = first;
        first = first.getNext();
        size--;
    }
    else{
        int k=0;
        Node<T> cur = first;
        while(k<pos-1){
            if(cur.getNext()==null){break;}
            cur = cur.getNext();
            k++;
        }
        toremove = cur.getNext();
        cur.setNext(cur.getNext().getNext());
        size--;
    }
    return toremove.getValue();
}

   public SinglyLinkedList<T> remove(int[] a) {
    if(a.length == 0){return copy();}
    SinglyLinkedList<T> nova = copy(); 
    for(int i=0;i<a.length;i++){
        int pos = a[i]-i;
        nova.remove(pos);
    }
    return nova;
   }
    public SinglyLinkedList<T> copy(){
       SinglyLinkedList<T> list = new SinglyLinkedList<>();
       Node<T> cur = first;
       while(cur!=null){
        list.addLast(cur.getValue());
        cur = cur.getNext();
       }
       return list;
    }
    public void duplicate(){
        if(isEmpty()){
            return;
        }
        Node<T> cur = first;
        while(cur!=null){
            Node<T> proximo = new Node<>(cur.getValue(),cur.getNext());
            cur.setNext(proximo);
            cur = cur.getNext().getNext();
            size++;
        }
    }
    public void duplicate(int pos){
        if(pos<0 || pos>size || isEmpty()){
            return;
        }
        Node<T> cur = first;
        int k=0;
        while(k<pos){            
            cur = cur.getNext();
            k++;
        }
        Node<T> proximo = new Node<>(cur.getValue(),cur.getNext());
        cur.setNext(proximo);
        size++;
    }

    public int count(T value){
        if(isEmpty()){return 0;}
        int count = 0;
        Node<T> cur = first;
        while(cur!=null){
            if(cur.getValue().equals(value)){
                count++;
            }
            cur = cur.getNext();
        }
        return count;  
    }


   public void removeAll(T value){
    while(first!=null && first.getValue().equals(value) ){
        first = first.getNext();
        size--;
    }
    if(first!=null){
        Node<T> cur = first;
        while(cur!=null && cur.getNext()!=null){
            if(cur.getNext().getValue().equals(value)){
                cur.setNext(cur.getNext().getNext());
                size--;
            }
            else{
                cur = cur.getNext();
                }
            }
        }
    }
    public SinglyLinkedList<T> reverse(){
    SinglyLinkedList<T> list = new SinglyLinkedList<>();
    if(size==0){
        return list;
        }
    else{
        Node<T> cur = first;
        for(int i=0;i<size;i++){
            list.addFirst(cur.getValue());
            cur = cur.getNext();    
        }
        return list;
        }
    }
    public int[] occurrences(T elem){
        List<Integer> list = new ArrayList<>();
        Node<T> cur = first;
        for(int i=0;i<size;i++){
            if(cur.getValue().equals(elem)){
                list.add(i);
            }
            cur = cur.getNext();
        }
        if(list.isEmpty()){return null;}
        int[] out = new int[list.size()];
        for(int i=0;i<list.size();i++){
            out[i] = list.get(i);
        }
        return out;
    } 


    public void remove(SinglyLinkedList<T> toRemove){
        Node<T> cur_1 = toRemove.first;
        List<T> list = new ArrayList<>();
        while(cur_1!=null){
            list.add(cur_1.getValue());
            cur_1 = cur_1.getNext();
        }
        while(first!=null && list.contains(first.getValue())){
            first = first.getNext();
            size--;
        }
        if(first!=null){
        Node<T> cur = first;
        while(cur!=null && cur.getNext()!=null){
            if(list.contains(cur.getNext().getValue())){
                cur.setNext(cur.getNext().getNext());
                size--;
            }
            else{
                cur = cur.getNext();
            }
        }
    }
    }

    public SinglyLinkedList<T> cut(int a, int b){
        SinglyLinkedList<T> list = new SinglyLinkedList<>();
        Node<T> cur = first;
        int k=0;
        while(k<a){
            cur = cur.getNext();
            k++;
        }
        for(int i=a;i<=b;i++){
            list.addLast(cur.getValue());
            cur = cur.getNext();
        }
        return list;
    }
    public void shift(int k){
        int actual = k % size;
        int i=0;
        while(i<actual){
            addFirst(getLast());
            removeLast();
            i++;
        }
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
}

