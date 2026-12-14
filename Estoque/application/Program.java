package Estoque.application;
import Estoque.entities.Product;
import java.util.Scanner;
import java.util.Locale;
public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);        
        System.out.println("Enter the product data: ");
        System.out.print("Name: ");
        String name=sc.nextLine();

        System.out.print("Price: ");
        double price=sc.nextDouble();
        
        System.out.print("Quantity in stock: ");
        int quantity=sc.nextInt();
        
        Product product = new Product(name, price, quantity);

        System.out.println();
        
        System.out.println("Product data: "+product);
        System.out.println();
        
        System.out.println("Enter the number of products to be added in stock: ");
        int add=sc.nextInt();
        product.addProducts(add);
        
        System.out.println();
        System.out.println("Update data: "+product);
        
        System.out.println();
        System.out.println("Enter the number of products to be removed in stock: ");
        
        int remo=sc.nextInt();
        product.removeProducts(remo);
        
        System.out.println();
        System.out.println("Update data: "+product);


        sc.close();
    }
}
    