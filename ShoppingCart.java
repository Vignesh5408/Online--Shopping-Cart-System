import java.util.*;

class ShoppingCart {
    public static void main(String[] args) {

        HashMap<String, Integer> cart = new HashMap<>();

        cart.put("Laptop", 1);
        cart.put("Mouse", 2);
        cart.put("Keyboard", 1);

        System.out.println("Shopping Cart:");

        int total = 0;

        for (String item : cart.keySet()) {
            int price = item.equals("Laptop") ? 50000 :
                        item.equals("Mouse") ? 500 :
                        1000;

            int quantity = cart.get(item);
            int amount = price * quantity;

            System.out.println(item + " x " +
                quantity + " = Rs." + amount);

            total += amount;
        }

        System.out.println("Total Bill: Rs." + total);

        cart.remove("Mouse");

        System.out.println("After Removing Mouse:");
        System.out.println(cart);
    }
}
