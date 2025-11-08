import java.util.*;
public class ED231{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int dias = in.nextInt();
        List<Integer> casos = new ArrayList<>();
        in.nextLine();
        for(int i=0;i<dias;i++){
            if(in.hasNextInt())
            casos.add(in.nextInt());}
        in.nextLine();
        int flag = in.nextInt();
        if(flag==1){
            int max = Integer.MIN_VALUE;
            int min = Integer.MAX_VALUE;
            for(int i=1;i<dias;i++){
                int value = casos.get(i)-casos.get(i-1);
                if(value<min){min=value;}
                if(value>max){max=value;}
            }
            System.out.println(min + " " + max);
        }
        if(flag==2){
            int n_prog = 0;
            int atual = 0;
            int max = Integer.MIN_VALUE;
            int i=1;
            while(i<dias){
                double value = (double)(casos.get(i)-casos.get(i-1))/casos.get(i-1);
                if(value <= 0.05){
                    if(atual==0){
                    n_prog ++;
                    }
                    atual++;
                    if(i==dias-1){
                    max = Math.max(max,atual);
                    
                    }
                }
                else if(value > 0.05){
                    max = Math.max(max,atual);
                    atual=0;
                    
                }
    
                i++;
            }
            System.out.println(n_prog +" "+max);
        }
        if(flag==3){
            int max = Integer.MIN_VALUE;
            for(int i=0;i<dias;i++){
                max = Math.max(max,casos.get(i));
            }
            char[][] m = new char[max/100][dias+1];
            for(int i=0;i<max/100;i++){
                Arrays.fill(m[i],'.');
            }
            for(int i=0;i<max/100;i++){
                for(int j=0;j<dias;j++){
                    int n_pontos = casos.get(j)/100;
                        if (n_pontos>=max/100-i){
                            m[i][j] ='#';
                        }
                    }             
                }
                
            


            for(int i=0;i<max/100;i++){
                for(int j=0;j<dias;j++){
                    System.out.print(m[i][j]);
                }
                System.out.println();
            }

        }
    }
}
