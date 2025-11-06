import java.util.Scanner;

public class palin {
    public static void main(String[] args) {
        Scanner stdin = new Scanner(System.in);
        
        int N = stdin.nextInt();
        
        System.out.println(N); 
        
        stdin.nextLine();
        
        for (int linhaatual = 0; linhaatual < N; linhaatual++) {
            if (stdin.hasNextLine()) { 
                String inputLine = stdin.nextLine();
                
                if (ehPalindromo(inputLine)) { 
                    System.out.println("sim");
                } else {
                    System.out.println("nao");
                }
            } else {
                 break; 
            }
        }

        stdin.close(); 
    }

    public static boolean ehPalindromo(String texto) {
        String textoLimpo = texto.toLowerCase().replaceAll("[^a-z0-9]", "");
        
        int left = 0;
        int right = textoLimpo.length() - 1;

        while (left < right) {
            if (textoLimpo.charAt(left) != textoLimpo.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}