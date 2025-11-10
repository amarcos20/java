import java.util.*;
class Processo{
    String name;
    int tempo;
    Processo(String a, int b){
        name = a;
        tempo = b;
    }
    @Override
    public String toString(){
        return name+" "+tempo;
    } 
}
public class ED237{

    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int T = in.nextInt();
        in.nextLine();
        int N = in.nextInt();
        int k=0;
        LinkedListQueue<Processo> list = new LinkedListQueue<>();
        int TEMPO_TERMINAÇÃO=0;
        int NUM_ITERAÇÕES=0;
        Map<String,List<Integer>> mapa = new HashMap<>();
        while(k<N){
            in.nextLine();
            String name = in.next();
            int tempo = in.nextInt();
            Processo processo = new Processo(name,tempo);
            list.enqueue(processo);
            k++;
        }
        while(list.size()>0){
            List<Integer> out = new ArrayList<>();
            if(list.first().tempo > T){
                TEMPO_TERMINAÇÃO+=T;
                NUM_ITERAÇÕES++;
                list.first().tempo = list.first().tempo-T; 
                list.enqueue(list.dequeue());
            }
            else if(list.first().tempo <= T){
                TEMPO_TERMINAÇÃO+=list.first().tempo;
                NUM_ITERAÇÕES++;
                out.add(TEMPO_TERMINAÇÃO);
                out.add(NUM_ITERAÇÕES);
                mapa.put(list.first().name,out);
                list.dequeue();
            }
            k++;
        }
        mapa.entrySet().stream().sorted(Comparator.comparing(entry->entry.getValue().get(0))).forEach(
            entry -> {
                String key = entry.getKey();
                List<Integer> values = entry.getValue();
                System.out.println(key +" "+values.get(0)+" "+values.get(1)); 
    }
        );
    }
}
