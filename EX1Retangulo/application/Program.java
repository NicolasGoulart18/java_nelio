package EX1Retangulo.application;
import java.util.Locale;
import java.util.Scanner;

import EX1Retangulo.entities.Retangulo;
public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc =new Scanner(System.in);

        Retangulo rect = new Retangulo();

        System.out.println("Enter rectangle width and height");
        rect.width=sc.nextDouble();
        rect.heigth=sc.nextDouble();

        System.out.printf("AREA = %.2f",rect.area());
        System.out.println();
        System.out.printf("PERIMETER = %.2f",rect.perimeter());
        System.out.println();
        System.out.printf("DIAGONAL = %.2f",rect.diagonal());        

        sc.close();
    }
}
