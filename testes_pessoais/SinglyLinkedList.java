public class SinglyLinkedList<T>{
    private Node<T> first;
    private int size;
    public SinglyLinkedList(){
        first = null;
        size = 0;
    }
    public int size(){
        return size;
    }
    public boolean isempty(){
        return (size==0);
    }
    public void addfirst(T value){
        Node<T> n = new Node<T>(value, first);
        first = n;
        size++;
    }
    public void addlast(T value){
        Node<T> n = new Node<>(value, null);
        Node<T> cur = this.first;
        if (isempty()){
            first = n;
        }
        while (cur.get_next() != null)
            cur = cur.get_next();
        cur.set_next(n);
        size++;
    }
    public T getFirst(){
        return first.getValue();
    }
    String toString(){
        String ans = "{";
        Node<T> cur=first;
        while(cur !=null)
        if (i!=0) ans +=",";
            ans += cur.getValue();
            cur = cur.get_next();

        ans += "}";
        return ans;

    }
    

}