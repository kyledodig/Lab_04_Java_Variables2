public class Task3 {
    public static void main(String[] args) {
        double initialBalance = 5000;
        double interestRate = 0.17;
        double totalFirst = (initialBalance * interestRate) + initialBalance;
        double totalSecond = (totalFirst * interestRate) + totalFirst;

        System.out.println("Initial Balance Credit Card Balance: " + initialBalance);
        System.out.println("Balance after one month: " + totalFirst);
        System.out.println("Balance after two months: " + totalSecond );

    }
}
