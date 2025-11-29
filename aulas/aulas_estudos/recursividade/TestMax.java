import java.util.*;
public class TestMax{
    //calcula o maximo entre as posicoes START E END
    static int maxIt(int v[], int start, int end){
        int Maxsofar = v[start];
        for(int i=start+1;i<end;i++){
            Maxsofar = Math.max(Maxsofar, v[i]);
        }
        return Maxsofar;

    }
    static int maxIt_recursividade(int v[], int start, int end){
        if(start==end){return start;}
        int max = maxIt_recursividade(v,start+1,end);
        return Math.max(max,v[start]);
    }
    static int maxrec2(int[] v, int start, int end){
        if(start==end){return v[start];}
        int middle = (start + end) /2;
        int max1 = maxrec2(v,start,middle);
        int max2 = maxrec2(v,middle+1,end);
        return Math.max(max1,max2);

        
    }

    public static void main(String[] args){
        int v[] = {1,2,3,4,5,6};
        System.out.println(Arrays.toString(v));
        System.out.println(maxrec2(v,0,5));

    }

}