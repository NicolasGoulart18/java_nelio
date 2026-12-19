package VetoresPart2.application;
import java.util.Scanner;

import Estoque.entities.Product;

import java.util.Locale;
public class Program {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt(); 
        Product[] vect= new Product[n];
        
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            String name=sc.nextLine();
            double price=sc.nextDouble();
            vect[i]=new Product(name, price);



        }


        double sum=0.0;
        for (int i = 0; i < n; i++) {
            sum += vect[i].getPrice();  //  Nesse caso utilizo o.getPrice();Pq estamos acessando um constructo, porem queremos pegar o price
        }

        double avg=sum/n;

        System.out.printf("AVERAGE PRICE: %.2f%n",avg);


        sc.close();
    }
}