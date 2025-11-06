import java.util.*;
public class ED235{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n_triangulos = in.nextInt();
        int k=0;    
        in.nextLine();
        while(k<n_triangulos){
            int size = in.nextInt();
            char[][] m = new char[size][size];
            for(int i=0;i<size;i++){
                Arrays.fill(m[i],'.');
            }
            for(int i=0;i<size;i++){
               for(int j=0;j<size-i;j++){
                    m[i][j] = '#';
                }
            }
            for(int i=0;i<size;i++){
                for(int j=0;j<size;j++){
                    System.out.print(m[i][j]);
                }

                System.out.println();
            }
                if(in.hasNextLine()){
                    in.nextLine();
                    k++;
                }
                else{break;}
        }
    in.close();   
    }
}