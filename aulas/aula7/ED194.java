public class ED194{
    public static void reverse(MyStack<Integer> s, int n){
        int[] retirados = new int[s.size()];
        if (s.isEmpty())return;
        for(int i=0;i<n;i++){
            retirados[i] = s.pop();
        }
        for(int i=0;i<n;i++){
            s.push(retirados[i]);
            }
        }
}
