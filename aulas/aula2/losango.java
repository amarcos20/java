import java.util.Scanner;

public class losango {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Insere a largura (ímpar): ");
        int largura = scanner.nextInt();

        int meio = largura / 2;

        // Parte superior do losango
        for (int i = 0; i <= meio; i++) {
            int pontos = meio - i;
            int estrelas = 2 * i + 1;

            System.out.print(".".repeat(pontos));
            System.out.print("*".repeat(estrelas));
            System.out.println(".".repeat(pontos));
        }

        // Parte inferior do losango
        for (int i = meio - 1; i >= 0; i--) {
            int pontos = meio - i;
            int estrelas = 2 * i + 1;
            System.out.print(".".repeat(pontos));
            System.out.print("*".repeat(estrelas));
            System.out.println(".".repeat(pontos));
        }

        scanner.close();
    }
}

