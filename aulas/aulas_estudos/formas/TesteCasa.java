import java.util.*;
public class TesteCasa{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int size1 = in.nextInt();
        int size2 = in.nextInt();
        Casa casa = new Casa(size1);
        casa.construir_casa();
        casa.printit();
    }
}