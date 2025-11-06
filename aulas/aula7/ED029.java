import java.util.*;
public class ED029{
    private int numero_avioes_levantar;
    private int numero_avioes_aterrar; 
    private LinkedListQueue<String> a_aterrar;
    private LinkedListQueue<String> a_levantar;
    private LinkedListQueue<Integer> a_aterrar_tempo;
    private LinkedListQueue<Integer> a_levantar_tempo;


    ED029(int a, int b){
        this.numero_avioes_aterrar = b;
        this.numero_avioes_levantar = a;
        this.a_aterrar = new LinkedListQueue<>();
        this.a_levantar = new LinkedListQueue<>();
        this.a_aterrar_tempo = new LinkedListQueue<>();
        this.a_levantar_tempo = new LinkedListQueue<>();

    }
    void ler_avioes(Scanner in){
        for(int i=0;i<numero_avioes_levantar;i++){
            String aviao_levantar = in.next();
            int tempo = in.nextInt();
            a_levantar.enqueue(aviao_levantar);
            a_levantar_tempo.enqueue(tempo);

        }
        for(int i=0;i<numero_avioes_aterrar;i++){
            String aviao_aterrar = in.next();
            int tempo = in.nextInt();
            a_aterrar.enqueue(aviao_aterrar);
            a_aterrar_tempo.enqueue(tempo);

        }
    }
    void verify(){
        List<String> L_names_ordered = new ArrayList<>();
        List<String> A_names_ordered = new ArrayList<>();
        Map<String, Integer> delays_map = new HashMap<>();
        for (int i = 0; i < numero_avioes_levantar; i++) {
            String name = a_levantar.dequeue();
            a_levantar.enqueue(name);
            L_names_ordered.add(name);
        }
        for (int i = 0; i < numero_avioes_aterrar; i++) {
            String name = a_aterrar.dequeue();
            a_aterrar.enqueue(name);
            A_names_ordered.add(name);
        }
        long current_time = 0;
        while (!a_levantar.isEmpty() || !a_aterrar.isEmpty()) {

        
        

    }

    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int casos =  in.nextInt();
        while(in.hasNextInt()){
            if(!in.hasNextInt()){break;}
            int a = in.nextInt();
            int b = in.nextInt();
            ED029 caso = new ED029(a,b);
            caso.ler_avioes(in);





        }

    }
}
}