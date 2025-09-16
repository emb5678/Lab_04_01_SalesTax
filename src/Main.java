import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double taxRate = 0.05;

        System.out.print("What is the price of your item (in a whole number)?");
        int price = scanner.nextInt();

        double salesTax = price * taxRate;

        double finalPrice = price + salesTax;

        System.out.println("Your price was:" + price);
        System.out.println("Your final price is: " + finalPrice);

        scanner.close();
    }
}