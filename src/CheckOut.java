import java.util.Scanner;

public class CheckOut {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        double total = 0;
        double itemPrice;
        boolean moreItems;

        do {
            itemPrice = SafeInput.getRangedDouble(
                    in, "Enter the item price", 0.50, 99.99);

            total = total + itemPrice;

            moreItems = SafeInput.getYNConfirm(
                    in, "Do you have more items");

        } while (moreItems);

        System.out.printf("\nYour total is: $%.2f%n", total);
    }
}