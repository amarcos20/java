import java.util.Scanner;

public class username{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        String username;
        System.out.print("enter yout username: \n");
        username = scanner.nextLine();
        if (username.length() < 4 || username.length() > 12){
            System.out.print("Não esta correto\n");
        }
        else if (username.contains("_") || username.contains(" ")){
            System.out.print("burro\n");
        }
        scanner.close();
    }
}