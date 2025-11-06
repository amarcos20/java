public class listascirculares{
    private Node<T>last;
    private int size;

    listascirculares(){
        last = null;
        size=0;
    }
    public int size(){
        return size;
    }
    public boolean isEmpty(){
        return (size==0);
    }
    public T getFirst(){
        if(isEmpty()) return null;
        return last.get_next().getValue();
    }
    public  T getLast(){
        return last;
    }
    public void rotate(){
        if(!isEmpty()){
            last = last.get_next();
        }
    }
    public void addfirst(T v){
        if (isEmpty()){
        last = new Node<T>(v,null);
        last.set_next(last);
    }else{
        Node<T> newNode = new Node<>(v,last.getNext());
    }
    size ++;
    }
    public void addlast(T v){
        addfirst(v);
        last = last.get_next();
    }
    public removefirst(){
        if(isEmpty())return;
        if(size==1) last=null;
        else last.set_next(last.get_next().get_next());
        size--;
    }
    
    public void removeLast() {
        if (isEmpty()) return;
        if (size == 1) {
            last = null;
        } else {
            Node<T> current = last.getNext();
            while (current.getNext() != last) {
                current = current.getNext();
            }
            current.setNext(last.getNext());
            last = current;
        }
        size--;
    }
}