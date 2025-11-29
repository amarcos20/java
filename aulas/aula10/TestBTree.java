// -----------------------------------------------------------
// Estruturas de Dados 2024/2025 (CC1007) - DCC/FCUP
// http://www.dcc.fc.up.pt/~fds/aulas/EDados/2425/
// -----------------------------------------------------------
// Exemplo de utilizacao da uma arvore binaria
// Ultima alteracao: 26/04/2018
// -----------------------------------------------------------

import java.util.Scanner;

public class TestBTree {
   public static void main(String[] args) {
      // Ler arvore de inteiros em preorder
      Scanner in = new Scanner(System.in);
      BTree<Integer> t = LibBTree.readIntTree(in);
      t.printDFS();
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
      System.out.print(ED211.countEven(t));
   }
}
