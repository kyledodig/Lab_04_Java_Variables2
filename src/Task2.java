import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter your monthly maintenance cost for Winter: ");
        double theWinter = input.nextDouble();
        System.out.print("Please enter your monthly maintenance cost for Spring: ");
        double theSpring = input.nextDouble();
        System.out.print("Please enter your monthly maintenance cost for Summer: ");
        double theSummer = input.nextDouble();
        System.out.print("Please enter your monthly maintenance cost for Fall ");
        double theFall = input.nextDouble();
        System.out.println("Your total yearly maintenance cost is " + (theWinter + theSpring + theSummer + theFall) + " dollars.");
    }
}
