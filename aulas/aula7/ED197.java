public class ED197{
    public static MyQueue<Integer> merge(MyQueue<Integer> a, MyQueue<Integer> b){
        LinkedListQueue<Integer> list = new LinkedListQueue<>();
        while(!a.isEmpty() || !b.isEmpty()){
        if(a.isEmpty() || b.isEmpty()){break;}

        if(a.first() <= b.first()){
            list.enqueue(a.dequeue());
            
        }
        else {
            list.enqueue(b.dequeue());
        }

        }
        while (!a.isEmpty()) {
            list.enqueue(a.dequeue());
        }
        
        while (!b.isEmpty()) {
            list.enqueue(b.dequeue());
        }
    return list;  
    }
}