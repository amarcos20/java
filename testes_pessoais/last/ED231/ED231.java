import java.util.*;
public class ED231{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int N = in.nextInt();
        in.nextLine();
        List<Integer> list = new ArrayList<>();
        for(int i=0;i<N;i++){
            if(in.hasNextInt()){
            list.add(in.nextInt());
            }
        }
        in.nextLine();
        int flag = in.nextInt();
        if(flag==1){
            int max = Integer.MIN_VALUE;
            int min = Integer.MAX_VALUE;
            for(int i=1;i<N;i++){
                int aumento = list.get(i)-list.get(i-1);
                if(aumento<min){min = aumento;}
                if(aumento>max){max = aumento;}

            }
            System.out.println(min +" "+max);
        }
        if(flag==2){
            int max_dias = Integer.MIN_VALUE;
            int total = 0;
            int atual = 0;
            for(int i=1;i<N;i++){
                double aumento = (double)(list.get(i)-list.get(i-1))/list.get(i-1);
                if(aumento<=0.05){
                    if(atual==0){
                        total++;
                    }
            
                    atual++;
                    if(atual > max_dias){
                        max_dias = atual;  
                }
                }
                else if(aumento>0.05){
                    
                    atual = 0;
                }
            }
            System.out.println(total + " " +max_dias);
        }
        else if(flag==3){
            int max = Integer.MIN_VALUE;
            for(int i=0;i<N;i++){
                int valor = list.get(i);
                max = Math.max(valor,max);
            }
            int maxgraph = max/100;
            char[][] m = new char[maxgraph][N];
            for(int i=0;i<maxgraph;i++){
               Arrays.fill( m[i] , '.');
            }

            for(int i=0;i<maxgraph;i++){
                for(int j=0;j<N;j++){
                    if((list.get(j)/100)>=maxgraph-i){
                        m[i][j] = '#';
                    }
                }
            }
            for(int i=0;i<maxgraph;i++){
                for(int j=0;j<N;j++){
                    System.out.print(m[i][j]);
                    }
                    System.out.println();
                }

        }
    }
}