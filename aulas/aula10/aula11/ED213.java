public class ED213{
    static int best;
    static String BestPath;
    public static String maxSum(BTree<Integer> t ){
        best=0;
        maxSum(t.getRoot(),0,"");
        return BestPath;
    }
    private static void maxSum(BTNode<Integer> n, int sum, String path){
        if(n==null)return;
        sum+=n.getValue();
        if(n.getLeft()==null && n.getRight()==null){
            if(sum > best){
                best = sum;
                BestPath=path;
            }
        }
    
    maxSum(n.getLeft(),sum, path+"E");
    maxSum(n.getRight() ,sum , path +"D");
    }
}