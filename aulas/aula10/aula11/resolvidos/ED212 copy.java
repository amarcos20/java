import java.util.*;
public class ED212{
    public static int[] sumLevels(BTree<Integer> t){
        int[] ans = new int[t.depth()+1];
        sumLevels(t.getRoot(),ans,0);
        return ans;
    }
    private static void sumLevels(BTNode<Integer> n,int[] ans, int i){
        if(n==null){return;}
        ans[i] += n.getValue();
        sumLevels(n.getLeft(),ans,i+1);
        sumLevels(n.getRight(),ans,i+1);
    }
}