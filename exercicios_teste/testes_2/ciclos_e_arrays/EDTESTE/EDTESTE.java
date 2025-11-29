import java.util.*;
class Aluno{
    String nome;
    String cadeira;
    int nota;
    Aluno(String a,String b, int c){
        nome = a;
        cadeira = b;
        nota = c;
    }
}
public class EDTESTE{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int N = in.nextInt();
        int flag = in.nextInt();
        int k = 0;
        in.nextLine();
        List<Aluno> alunos = new ArrayList<>();
            if (flag==1){
            Set<String> cadeiras = new HashSet<>();
            while(k<N){
            String nome = in.next();
            String cadeira = in.next();
            int nota = in.nextInt();
            Aluno aluno = new Aluno(nome,cadeira,nota);
            alunos.add(aluno);
                for(Aluno a:alunos){
                    cadeiras.add(a.cadeira);
                }
                k++;

                }
                System.out.println(cadeiras.size());
            }
            if(flag==2){
                String out = "";
                Set<String> n = new HashSet<>();
                while(k<N){
                String nome = in.next();
                String cadeira = in.next();
                int nota = in.nextInt();
                Aluno aluno = new Aluno(nome,cadeira,nota);
                alunos.add(aluno);
                k++;
                }
                int min = Integer.MAX_VALUE;
                for(Aluno a:alunos){
                    if(a.nota<min){
                        min = a.nota;
                        out = a.cadeira;
                    }
                }
                n.add(out);
                for(Aluno a:alunos){
                    if(a.nota==min){
                        out = a.cadeira;
                        n.add(out);
                    }
                }
                k++;

                
                for(String y : n){
                    System.out.println(y);
                
                }
            }
    
        
        if(flag==3){
            Map<String,List<Integer>> mapa = new TreeMap<>();
            
            while(k<N){
                String nome = in.next();
                String cadeira = in.next();
                int nota = in.nextInt();
                Aluno aluno = new Aluno(nome,cadeira,nota);
                alunos.add(aluno);
                k++;
            }
            for(Aluno a: alunos){
            int passou = 0;
            int nao_passou = 0;
                    if(a.nota>=10){
                        passou ++;
                        List<Integer> intermediario = new ArrayList<>();
                        if(mapa.containsKey(a.cadeira)){
                        intermediario.add(passou+mapa.get(a.cadeira).get(0));
                        intermediario.add(nao_passou);
                        mapa.put(a.cadeira, intermediario);
                        }
                        else{
                        intermediario.add(passou);
                        intermediario.add(nao_passou);
                        mapa.put(a.cadeira, intermediario);

                        }
                    }
                    else{
                        nao_passou ++;
                        List<Integer> intermediario = new ArrayList<>();
                        if(mapa.containsKey(a.cadeira)){
                        intermediario.add(passou);
                        intermediario.add(nao_passou+mapa.get(a.cadeira).get(1));
                        mapa.put(a.cadeira, intermediario);
                        }
                        else{
                            intermediario.add(passou);
                            intermediario.add(nao_passou);
                            mapa.put(a.cadeira,intermediario);

                        }
                    }
                }
                mapa.forEach((key,value)->{
                    System.out.println(key +" "+value);
                });
            }
        }
    }

