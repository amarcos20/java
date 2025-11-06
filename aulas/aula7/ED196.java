public class ED196{
    public static void process(MyQueue<String> q, MyQueue<String> a, MyQueue<String> b){
        while(!q.isEmpty()){{
            if (q.isEmpty()) {
                break; 
            }
                String out = new String(q.dequeue());
                if (q.first().equals("A")){
                    a.enqueue(out);
                    q.dequeue();
                }
                else if (q.first().equals("B")){
                    b.enqueue(out);
                    q.dequeue();
                }
                else if(q.first().equals("X")){
                    if(a.size() > b.size()){
                        b.enqueue(out);
                        q.dequeue();
                    }
                    else if(b.size()>a.size()) {
                        a.enqueue(out);
                        q.dequeue();
                    }
                    else{q.dequeue();}
                }
                }        
            }
        }
    }
