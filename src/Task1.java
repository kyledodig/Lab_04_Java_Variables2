import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {

        System.out.println("What is the price?");
        Scanner input = new Scanner(System.in);
        double price = input.nextDouble();
        double salesTax = price * .05;
        double total = price + salesTax;

        System.out.println("The price is: " + price);
        System.out.println("The sales tax is: " + salesTax);
        System.out.println("The total is: " + total);
   }
}