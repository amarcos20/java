import java.util.*;
public class ED198{
    public static int maxSubarraySumKadane(int[] v) {
        if (v == null || v.length == 0) {
            return 0; 
        }
        int maxCurrent = v[0]; 
        int maxGlobal = v[0];

        for (int i = 1; i < v.length; i++) {
            maxCurrent = Math.max(v[i], maxCurrent + v[i]);
            // Atualiza o máximo global se o maxCurrent for melhor
            if (maxCurrent > maxGlobal) {
                maxGlobal = maxCurrent;
            }
        }
        return maxGlobal;
    }
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n=in.nextInt();
        int[] v = new int[n];
        for(int i=0;i<n;i++){
            v[i] = in.nextInt();
        }
        int maxsofar = maxSubarraySumKadane(v);
        System.out.println(maxsofar);
    }
}