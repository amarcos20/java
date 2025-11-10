import java.util.*;


public class ED007 {

    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int N = in.nextInt();
        in.nextLine();
        int k=0;
        while(k<N){
            LinkedListStack<String> stack = new LinkedListStack<>();
            List<String> a = new ArrayList<>();
            String expressao;
            if(in.hasNextLine()){expressao = in.nextLine();}
            else{return;}
            String[] expressa_list = expressao.split("\\s+");
            boolean sim = true; 
            for(int j=0;j<expressa_list.length;j++){
                a.add(expressa_list[j]);
            }
            for(int i=0;i<a.size();i++){
                String elem = a.get(i);
                if(elem.equals("{") || elem.equals("[") || elem.equals("(")){
                    stack.push(elem);
                }
        
                else if (elem.equals("}")){
                    if(stack.top()==(null)){
                        System.out.printf("Erro na posicao %d%n", i*2);
                        sim = false;
                        break;
                            }
                    else if(!stack.top().equals("{")){
                        sim = false;
                                System.out.printf("Erro na posicao %d%n", i*2);
                                break;
                                }
                    else{
                        stack.pop();
                            }
                        }  
                else if (elem.equals(")")){
                    if(stack.top()==(null)){
                                System.out.printf("Erro na posicao %d%n", i*2);
                                sim = false;
                                break;
                            }
                    else if(!stack.top().equals("(")){
                        sim = false;
                              System.out.printf("Erro na posicao %d%n", i*2);
                                break;
                                
                    }
                    else{stack.pop();}
                        }

                else if (elem.equals("]")){
                    if(stack.top()==(null)){
                        sim = false;
                                System.out.printf("Erro na posicao %d%n", i*2);
                                break;
                                
                            }
                    else if(!stack.top().equals("[")){
                        sim = false;
                                System.out.printf("Erro na posicao %d%n", i*2);
                                break;
                                }
                
                    else{stack.pop();}
                        }
                
                else{continue;}
                }
        if(sim){
        if(stack.isEmpty()){
            System.out.println("Expressao bem formada");
            k++;
            continue;
        }
        else{
            System.out.println("Ficam parenteses por fechar");
            k++;
            continue;
        }

        }
        }
    }
}