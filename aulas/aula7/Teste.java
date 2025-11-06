public class Teste{
    public static void main(String[] args){
        LinkedListStack<Integer> s = new LinkedListStack<>();
        s.push(5);
        s.push(4);
        s.push(3);
        s.push(2);
        s.push(1);
        s.push(5);
        s.push(4);
        s.push(3);
        s.push(2);
        s.push(1);
        System.out.println(s.toString());
        ED194.reverse(s,5);
        System.out.println(s.toString());
        String st = new String("[[]]]");
        System.out.println(ED195.balanced(st));
        LinkedListQueue<String> teste = new LinkedListQueue<>();
        LinkedListQueue<String> A = new LinkedListQueue<>();
        LinkedListQueue<String> B = new LinkedListQueue<>();

        teste.enqueue("luis");
        teste.enqueue("B");
        teste.enqueue("luisa");
        teste.enqueue("A");
        teste.enqueue("pedro");
        teste.enqueue("A");
        teste.enqueue("joao");
        teste.enqueue("X");
        teste.enqueue("jose");
        teste.enqueue("X");
        teste.enqueue("miguel");
        teste.enqueue("B");
        System.out.println(teste.toString());
        ED196.process(teste,A,B);
        System.out.println(teste.toString());
        System.out.println(A.toString());
        System.out.println(B.toString());

        LinkedListQueue<Integer> a = new LinkedListQueue<>();
        LinkedListQueue<Integer> b = new LinkedListQueue<>();
        a.enqueue(1);
        a.enqueue(3);
        b.enqueue(2);
        b.enqueue(4);

        System.out.println(ED197.merge(a,b));
    }
}