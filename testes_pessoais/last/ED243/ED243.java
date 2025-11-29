import java.util.*;
public class ED243{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n_not_good = in.nextInt();
        List<Integer> not_good = new ArrayList<>();
        for(int i=0;i<n_not_good;i++){
            not_good.add(in.nextInt());
        }
        int n_pizzas = in.nextInt();
        in.nextLine();
        int count = 0;
        for(int i=0;i<n_pizzas;i++){
            List<Integer> pizza = new ArrayList<>();
            int n_ing = in.nextInt();
            int j=0;
            while(j<n_ing){
                pizza.add(in.nextInt());
                j++;
            } 
            Boolean achou = false;
            for(int k=0;k<n_not_good;k++){
                if(pizza.contains(not_good.get(k))){
                    achou = true;
                    continue;
                }
            }
            if(achou){
                count++;
            }
        }
        System.out.println(n_pizzas-count);
    }
}