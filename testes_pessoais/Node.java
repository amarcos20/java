public class Node<T>{
    private T value;
    private Node<T> next;
    Node(T v, Node<T> n){
        value = v;
        next = n;
    }
    public T get_value(){
        return this.value;
    }
    public Node<T> get_next(){
        return this.next;
    }
    public void set_value(T new_v){
        value = new_v;
    }
    public void set_next(Node<T> new_next){
        next = new_next;
    }


}
