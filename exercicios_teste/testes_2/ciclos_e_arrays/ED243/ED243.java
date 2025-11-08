import java.util.*;
class Pizza{
    List<Integer> ingredientes;
    Pizza(List<Integer> a){
        ingredientes = new ArrayList<>(a);
    }
}
public class ED243{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n_ingredientes = in.nextInt();
        List<Integer> a = new ArrayList<>();
        List<Pizza> pizzas = new ArrayList<>();
        int count = 0;
        int k=0;
        while(k<n_ingredientes){
            a.add(in.nextInt());
            k++;
        }
        in.nextLine();
        int n_pizzas=in.nextInt();
        for(int i=0;i<n_pizzas;i++){
            int n_i = in.nextInt();
            int j=0;
            List<Integer> b = new ArrayList<>();
            while(j<n_i){
                b.add(in.nextInt());
                j++;
            }
             pizzas.add(new Pizza(b));
        }
        for(Pizza pizza : pizzas){
            boolean tem_ingrediente = false;
            for(int ing : a){
                if (pizza.ingredientes.contains(ing)){
                    tem_ingrediente = true;
                    break;
            }
        }
        if(!tem_ingrediente){
            count++;
        }
    }
        System.out.println(count);
    }
}