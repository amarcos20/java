import java.util.*;
class Cultura{
    char[][] m;
    boolean[][] visited;
    int lins;
    int cols; 
    Cultura(int a, int b){
    m = new char[a][b];
    visited = new boolean[a][b];

    lins = a;
    cols = b;
    }
    public int  t(int y,int x){
        if(y<0 || y>=lins || x<0 || x>=cols){
            return 0;
        }
        if(visited[y][x]) return 0;
        if(m[y][x] != '#') {return 0;}
        int count = 1;
        visited[y][x] = true;
        count += t(y-1,x);
        count += t(y+1,x);
        count += t(y,x+1);
        count += t(y,x-1);
        count += t(y-1,x-1);
        count += t(y+1,x+1);
        count += t(y+1,x-1);
        count += t(y-1,x+1);
        return count;
    }
    public void print(){
        for(int i=0;i<lins;i++){
            for(int j=0;j<cols;j++){
                System.out.print(m[i][j]);
            }
            System.out.println();
        }
    }
}

public class ED200{
    public static void main(String[] args){
    Scanner in = new Scanner(System.in);
    int n =in.nextInt();
    int k =0;
    while(k < n){
        in.nextLine();
        int a = in.nextInt();
        int b = in.nextInt();
        int maxMicrobeSize=0;
        Cultura cultura = new Cultura(a,b);
        for(int i=0;i<a;i++){
            if(in.hasNext()){
            cultura.m[i] = in.next().toCharArray();
            }
        }
         for(int i=0;i<a;i++){
            for(int j=0;j<b;j++){
                int currentSize = cultura.t(i, j);
                if (currentSize > maxMicrobeSize) {
                    maxMicrobeSize = currentSize;
                    }                
            }
        }
        System.out.println(maxMicrobeSize);
        k++;
        }
    }
}