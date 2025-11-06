import java.util.Set;
import java.util.TreeSet;

public class TestTreeset {
    public static void main(String[] args){
        Set<Integer> s = new TreeSet<Integer>();
        s.add(1);
        s.add(2);
        s.add(3);
        s.add(4);
        System.out.println(s.size());
        System.out.println(s.contains(4));
    }
}