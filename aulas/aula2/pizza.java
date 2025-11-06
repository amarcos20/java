import java.util.*;

public class PizzaMario {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Ingredientes que o Mario não gosta
        int N = sc.nextInt();
        Set<Integer> ingredientesIndesejados = new HashSet<>();
        for (int i = 0; i < N; i++) {
            ingredientesIndesejados.add(sc.nextInt());
        }
    
        // Número de pizzas
        int P = sc.nextInt();
        int pizzasValidas = 0;

        for (int i = 0; i < P; i++) {
            int K = sc.nextInt();
            boolean podeComer = true;
            for (int j = 0; j < K; j++) {
                int ingrediente = sc.nextInt();
                if (ingredientesIndesejados.contains(ingrediente)) {
                    podeComer = false;
                }
            }
            if (podeComer) {
                pizzasValidas++;
            }
        }

        System.out.println(pizzasValidas);
        sc.close();
    }
}import java.util.*;

public class PizzaMario {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Ingredientes que o Mario não gosta
        int N = sc.nextInt();
        Set<Integer> ingredientesIndesejados = new HashSet<>();
        for (int i = 0; i < N; i++) {
            ingredientesIndesejados.add(sc.nextInt());
        }
    
        // Número de pizzas
        int P = sc.nextInt();
        int pizzasValidas = 0;

        for (int i = 0; i < P; i++) {
            int K = sc.nextInt();
            boolean podeComer = true;
            for (int j = 0; j < K; j++) {
                int ingrediente = sc.nextInt();
                if (ingredientesIndesejados.contains(ingrediente)) {
                    podeComer = false;
                }
            }
            if (podeComer) {
                pizzasValidas++;
            }
        }

        System.out.println(pizzasValidas);
        sc.close();
    }
}