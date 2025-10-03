
import java.util.Scanner;
void main() {
    Scanner in = new Scanner(System.in);
    double shippingCost = 0;
    double shippingTax = 0.02;
    double itemPrice = 0;
    double totalPrice = 0;
    String trash ="";

    System.out.print("Enter your item price");

    if(in.hasNextDouble()) {
        itemPrice = in.nextDouble();
        in.nextLine();
        if (itemPrice < 100) {
            shippingCost = itemPrice * shippingTax;
            totalPrice = itemPrice + shippingCost;
            System.out.println("Your shipping cost is " + shippingCost);
            System.out.println("Your total cost is " + totalPrice);
        }else {
            shippingCost = 0;
            totalPrice = itemPrice;
            System.out.println("Your shipping cost is " + shippingCost);
            System.out.println("Your total cost is " + totalPrice);
        }
    } else {
        trash =in.nextLine();
        System.out.print("You said your item price was " + trash);
        System.out.println("Run the program again and enter a valid amount");

    }
}
