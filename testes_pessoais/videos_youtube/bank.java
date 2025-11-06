import java.util.Scanner;
public class bank{
        static Scanner scanner = new Scanner(System.in);
        static double balance=0;

    public static void main(String[] args){
        int choice;
        boolean isRunning = true;
        while (isRunning){
        System.out.println("==================");
        System.out.println("1.Balance");
        System.out.println("2.withdra:w");
        System.out.println("3.Exit");
        System.out.println("==================");

        System.out.println("Choose action:\t");
        
        choice = scanner.nextInt();
        switch(choice){
            case 1 -> showbalance(balance);
            case 2 -> balance = balance-withdraw();
            case 3 -> isRunning = false;
            default -> System.out.print("Invalid Number");
        }
        }
    }
    static void showbalance(double balance){
        System.out.print("Your balance is " + balance + "$"+ "\n");
    }
    static double withdraw(){
        int amount;
        System.out.print(" What is the amount that you want to withdraw: ");
        amount = scanner.nextInt();
        if(amount>balance){System.out.print("Insufficient funds\n");}
        return amount;
        
    }

}
