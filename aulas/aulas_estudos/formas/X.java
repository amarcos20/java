import java.util.Scanner;
public class X{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n_lines = in.nextInt();
        char[][] m = new char[n_lines][n_lines];
        for (int i=0;i<n_lines;i++){
            for(int j=0;j<n_lines;j++){
                if(i==j){
                    m[i][j] = '*';
                }
                else{m[i][j] = ' ';}
            }
        }
        for (int i=0;i<n_lines;i++){
            int j=n_lines-1-i;
                    m[i][j] = '*';
            }
        

        for (int i=0;i<n_lines;i++){
            for(int j=0;j<n_lines;j++){
                System.out.print(m[i][j]);
            }
            System.out.println();
        }
    }
}