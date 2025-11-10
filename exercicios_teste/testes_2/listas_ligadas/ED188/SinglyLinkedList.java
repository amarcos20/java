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
   public SinglyLinkedList<T> remove(int[] a) {
    if(a.length == 0){return copy();}
    SinglyLinkedList<T> nova = copy(); 
    for(int i=0;i<a.length;i++){
        int pos = a[i]-i;
      if (isEmpty() || pos>=size || pos<0) return nova;
      T remove;
      if(pos==0){
        nova.first = nova.first.getNext();
      }
      else{
            Node<T> cur = nova.first;
            int k = 0;
            while (k<pos-1){
                if(cur.getNext()==null){break;}
                cur = cur.getNext();
                k++;
            }
            Node<T> toremove = cur.getNext();
            cur.setNext(toremove.getNext());
        }
        nova.size--;
    }
    return nova;
}
    public SinglyLinkedList<T> copy(){
        if(first == null){return null;}
        SinglyLinkedList<T> copy = new SinglyLinkedList<>();
        Node<T> cur = first;
        while(cur!=null){
            copy.addLast(cur.getValue());
            cur = cur.getNext();
        }
        return copy;
    }
    public void duplicate(int pos){
        Node<T> cur = first;
        int k=0;
        while(k<pos){
            cur = cur.getNext();
            k++;
        }
        Node<T> proximo = cur.getNext();
        Node<T> inserir = new Node<T>(cur.getValue(),proximo);
        cur.setNext(inserir);
        size++;
    }
    public int count(T value){
        Node<T> cur = first;
        int count = 0;
        while(cur!=null){
            if(cur.getValue().equals(value)){
                count++;
            }
            cur = cur.getNext();
        }
        return count;
    }
   public void removeAll(T value){
        while(first != null && first.getValue().equals(value)){
            first = first.getNext();
            size--;
        }
        if(first!=null){
        Node<T> cur = first;
        while(cur != null && cur.getNext() != null){
            if(cur.getNext().getValue().equals(value)){
                cur.setNext(cur.getNext().getNext()); 
                size--;
            } else {
                cur = cur.getNext();
            }
        }
    }
   }
   public SinglyLinkedList<T> reverse(){
    if(size==0){
        SinglyLinkedList<T> copy = new SinglyLinkedList<>();
        return copy;
    }
        SinglyLinkedList<T> copy = new SinglyLinkedList<>();
        int k=0;
        int t = size;
        while(k<t){
           copy.addFirst(first.getValue());
            k++;
            addLast(first.getValue());
            removeFirst();
            
        }
        return copy;
   }

    public int[] occurrences(T elem){
        List<Integer> oc = new ArrayList<>();
        int k=0;
        Node<T> cur = first;
        while(k<size){
            if (cur.getValue().equals(elem)){
                oc.add(k);
            }
            cur = cur.getNext();
            k++;
        }
        if(oc.size()==0){return null;}
        int[] oc_final = new int[oc.size()];
        for(int i=0;i<oc.size();i++){
            oc_final[i] = oc.get(i);
        }
        return oc_final;
    } 


    // public void remove(SinglyLinkedList<T> toRemove){
    //     Node<T> cur_1 = toRemove.first;
    //     Set<T> list = new HashSet<>();
    //     while(cur_1!=null){
    //         list.add(cur_1.getValue());
    //         cur_1 = cur_1.getNext();
    //     }

    //     if(first == null) {
    //         return;
    //     }

    //     while (first != null && list.contains(first.getValue())) {
    //         System.out.println("Removendo cabeça: " + first.getValue());
    //         if(first.getNext()==null){
    //             size--;
    //             first = first.getNext();
    //             return;
    //             }    
    //             size--;
    //             first = first.getNext();
    //         }

    //     Node<T> cur = first;
    //     while(cur.getNext()!=null){
    //         if(list.contains(cur.getNext().getValue())){
    //             cur.setNext(cur.getNext().getNext());
    //             size--;
    //         }
    //         else{
    //             cur = cur.getNext();
    //             }
    //     }
    // }

    public SinglyLinkedList<T> cut(int a, int b){
        Node<T> cur = first;
        int k = 0;
        SinglyLinkedList<T> nova = new SinglyLinkedList<T>();
        while(k<a){
            cur = cur.getNext();
            k++;
        }
        while(k<=b){
            nova.addLast(cur.getValue());
            cur = cur.getNext();
            k++;
        }
        return nova;
    }
    public void shift(int k){
        int i=0;
        while(i<k){
        Node<T> cur = first;
        while(cur.getNext()!=null){
            cur = cur.getNext();
        }
        addFirst(cur.getValue());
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

