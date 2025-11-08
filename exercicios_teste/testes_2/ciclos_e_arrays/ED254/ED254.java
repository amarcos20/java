import java.util.*;
public class ED254{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int N = in.nextInt();
        in.nextLine();
        int k = 0;
        while(k<N){
            int size = in.nextInt();
            char[][] m = new char[size][size];
            for(int i=0;i<size;i++){
                Arrays.fill(m[i],'.');
            }
            for(int i=0;i<size/2;i++){
                for(int j=0;j<size;j++){
                    if(i==j){m[i][j]='#';}
                }
            }
            for(int i=0;i<size/2;i++){
                int j = size-1-i;
                m[i][j] = '#';
            }

            for(int i=size/2;i<size;i++){
                m[i][size/2]='#';
                }
            
            for(int i=0;i<size;i++){
                for(int j=0;j<size;j++){
                    System.out.print(m[i][j]);
                }
                System.out.println();
            }
            k++;
        }
    }
}