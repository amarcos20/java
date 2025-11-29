import java.util.Scanner;

public class TestBTree {
   public static void main(String[] args) {
      // Ler arvore de inteiros em preorder
      Scanner in = new Scanner(System.in);
      int n = in.nextInt();
      for(int i=0;i<n;i++){
         BTree<Integer> t = LibBTree.readIntTree(in);
         t.printDFS();
         System.out.println(t.strict());
         System.out.println(t.numberLeafs());
         String s="ED";
            String s1="E";
            String s2="DD";
            String s3="R";
            String s4="DE";
            System.out.println(t.path(s));
            System.out.println(t.path(s1));
            System.out.println(t.path(s2));
            System.out.println(t.path(s3));
            System.out.println(t.path(s4));
            System.out.println(t.nodesLevel(1));
            System.out.print(ED211.countEven(t));

      }
   }
}
