// import java.util.*;
// class PIMPAMPUM{
//     String[] inter1;
//     List<String> frase;
//     int size;

//     PIMPAMPUM(String in){
//         frase = new ArrayList<>();
//         inter1 = in.split("\\s+");
//         for(int i=0;i<inter1.length;i++){
//             frase.add(inter1[i]);
//         }
//         size = inter1.length;
//         System.out.println(size);


//     }
// }

// public class ED006{
//     public static void main(String[] args){
//         Scanner in = new Scanner(System.in);
//         int N = in.nextInt();
//         int k=0;
//         while(k<N){
//             String frase = in.nextLine();
//             in.nextLine();
//             PIMPAMPUM jogo = new PIMPAMPUM(frase);
//             CircularLinkedList<String> amigos = new CircularLinkedList<>();
//             List<String> out = new ArrayList<>();
//             int n = in.nextInt();
//             for(int i=0;i<n;i++){
//                 String a = in.next();
//                 amigos.addLast(a);
//             }
//             int size = amigos.size()-1;
//             for(int j=0;j<size;j++){
//             for(int i=0;i<jogo.size-1;i++){
//                 amigos.rotate();
//             }
//                 System.out.println(amigos.getFirst()); 
//                 out.add(amigos.getFirst());
//                 amigos.removeFirst();
//             }
//             if(!out.contains("Carlos")){
//                 System.out.println("O Carlos nao se livrou");
//             }
//             else{
//                 String amigo = amigos.getLast();
//                 System.out.printf("O Carlos livrou-se (coitado do %s!)\n", amigo);
//             }
//             k++;
//         }
//     }

// }
import java.util.*;

public class ED006{
    private String frase;
    private int size;
    private CircularLinkedList<String> criancas;
    ED006(String frase){
        this.frase = frase;
        String[] palavras = this.frase.split("\\s+");
        this.size = palavras.length;
        this.criancas= new CircularLinkedList<>();
    }

    void ler(String[] nomes){
       for(String nome : nomes){
        criancas.addLast(nome);
       }
    }
    String verificar(){
        for(int i = 0; i < size-1; i++){
            criancas.rotate(); 
        }
        String nome = criancas.getFirst();
        criancas.removeFirst();
        return nome;
 
    }

    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n_casos = in.nextInt();
        in.nextLine();
        int i=0;
        while(i < n_casos){
            String frase = in.nextLine();
            int num_criancas = in.nextInt();
            String[] criancas = new String[num_criancas];
            String notfound = "";
            for(int j=0;j<num_criancas;j++){
                criancas[j]=in.next();
            }
            ED006 jogo = new ED006(frase);
            jogo.ler(criancas);
            String[] saiu = new String[num_criancas-1];
            for(int j=0;j<num_criancas-1;j++){
                saiu[j] = jogo.verificar();
            }
            List<String> saiuList = Arrays.asList(saiu);
            boolean carlos = saiuList.contains("Carlos");

            for(String nome_in : criancas){
                if(!saiuList.contains(nome_in)){
                    notfound += nome_in;
                    break;
                }
            }

            if(carlos){
                System.out.printf("O Carlos livrou-se (coitado do %s!)%n", notfound);
            }

            else {
                System.out.println("O Carlos nao se livrou");
            }
        
            i++;
            if (in.hasNextLine()) {
                in.nextLine();
            }
            }
            in.close();
        }    
}
