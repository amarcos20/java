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
        in.nextLine();
        int k=0;
        LinkedListQueue<Processo> list = new LinkedListQueue<>();
        int TEMPO_TERMINAÇÃO=0;
        int NUM_ITERAÇÕES=0;
        while(k<N){
            String n = in.next();
            int t = in.nextInt();
            Processo processo = new Processo(n,t);
            list.enqueue(processo);
            k++;
        }
        while(!list.isEmpty()){
            for(int i=0;i<list.size();i++){
                Processo atual = list.dequeue();
                int tempo_usado = Math.min(T,atual.tempo);
                    TEMPO_TERMINAÇÃO += tempo_usado;
                    atual.tempo = atual.tempo - tempo_usado;
                    NUM_ITERAÇÕES ++;
                    if(atual.tempo==0){
                        System.out.println(atual.name + " " + TEMPO_TERMINAÇÃO + " " + NUM_ITERAÇÕES);
                    }
                    else{
                        list.enqueue(atual);
                    }
                }
            }
        }
    }
