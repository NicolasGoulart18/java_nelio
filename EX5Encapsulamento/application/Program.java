package EX5Encapsulamento.application;

import java.util.Scanner;
import java.util.Locale;
public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter account number: ");
        int number=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter account holder: ");
        String holder=sc.nextLine();
        System.out.print("Is ther an initial deposit (y/n) ?");
        char response= sc.next().charAt(0);
        if (response=='y') {
            System.out.println("Enter initial deposit value: "); 
            double initialDeposit=sc.nextDouble();
        }
        sc.close(); 
    }
}
