public class Node<T>{
    private T value;
    private Node<T> next;
    Node(T value, Node<T> next){
        this.value = value;
        this.next = next;
    }
    T getValue(){
        return value;
    }
    Node<T> getNext(){
        return next;
    }
    void setNext(Node<T> next){
        this.next=next;
    }
    void setValue(T value){
        this.value=value;
    }
}