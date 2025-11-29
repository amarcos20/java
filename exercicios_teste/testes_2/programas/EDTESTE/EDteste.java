import java.util.*;
class Aluno{
    String nome;
    int minutos;
    Aluno(String a, int b){
        nome = a;
        minutos = b;
    }
    @Override
    public String toString(){
        return nome +" "+ minutos;
    }
}
public class EDteste{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int M = in.nextInt();
        in.nextLine();
        int N = in.nextInt();
        int k = 0;
        LinkedListQueue<Aluno> alunos = new LinkedListQueue<>();
        int dia =1;
        int TEMPO_RESTANTE=M;
        int TEMPO_UTILIZADO=0;
        while(k<N){
            in.nextLine();
            String nome = in.next();
            int minutos = in.nextInt();
            Aluno aluno = new Aluno(nome,minutos);
            int tempo = aluno.minutos;
            if(tempo<M){
                TEMPO_RESTANTE = TEMPO_RESTANTE - tempo;
                TEMPO_UTILIZADO += tempo;
                System.out.println(aluno.nome +" "+dia+" "+ TEMPO_RESTANTE);
            }
            else{
                continue;
                
            }
    k++;
        }
        
            
        }
    }

    
