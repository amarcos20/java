import java.util.*;

class Process{
    String name;
    int time;
    Process(String a, int time){
        this.name = a;
        this.time = time;
    }
    @Override
    public String toString() {
        return  "{" + name + " " + time + "}";
    }
}
class Resultado {
    String name;
    int curTime;
    int iteracoes;

    Resultado(String name, int curTime, int iteracoes) {
        this.name = name;
        this.curTime = curTime;
        this.iteracoes = iteracoes;
    }
}

public class ED237{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int T = in.nextInt();
        in.nextLine();
        int n_processos = in.nextInt();
        in.nextLine();
        LinkedListQueue<Process> list = new LinkedListQueue<>();
        int cur_time = 0;
        int iteracoes = 0;
        int i=0;
        List<Resultado> resultados = new ArrayList<>();
        while(i<n_processos){
            if(in.hasNext()){
            String nome = in.next();
            int tempo = in.nextInt();
            Process processo = new Process(nome,tempo);
            list.enqueue(processo);
            i++;
            }
            else{break;}
        }
            in.close();

        while(!list.isEmpty()){
            if(list.first().time > T){
                list.first().time = list.first().time - T; 
                cur_time += T;
                iteracoes++;
                list.enqueue(list.dequeue());
            }
            else if(list.first().time <= T){
                cur_time += list.first().time;
                iteracoes++;
                Process out = list.dequeue();
                resultados.add(new Resultado(out.name, cur_time, iteracoes));
            }
            if(list.isEmpty()){break;}
        }
        resultados.sort(Comparator.comparingInt(r -> r.curTime));
        for (Resultado r : resultados) {
            System.out.println(r.name + " " + r.curTime + " " + r.iteracoes);
        }
    }
}
