public class test{
    public static void main(String[] args){
        SinglyLinkedList<Integer> list  = new SinglyLinkedList<Integer>();
        for(int i=2;i<=10;i+=2){
            list.addLast(i);
        }
                System.out.println(list.toString());
        // System.out.println(list.get(0));
        // System.out.println(list.get(1));
        // System.out.println(list.get(2) );
        // System.out.println(list.get(3));
        // System.out.println(list.get(4) );
        // System.out.println(list.get(-1));
        // System.out.println(list.get(6));
        System.out.println(list.remove(0));
        System.out.println(list.remove(1));
        System.out.println(list.remove(2));
        System.out.println(list.remove(3));
        System.out.println(list.remove(-1));
        System.out.println(list.remove(0));
        System.out.println(list.toString());



    }

}