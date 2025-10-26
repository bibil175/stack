import java.util.*;

class Item {
    String name;
    int price;
    int qty;

    Item(String name, int price, int qty) {
        this.name = name;
        this.price = price;
        this.qty = qty;
    }

    int getSubtotal() {
        return price * qty;
    }
}

public class bags {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Stack<Item> stack = new Stack<>();        // for push, pop, peek experiment
        Queue<Item> queue = new LinkedList<>();   // to keep order of items

        String choice;

        do {
            System.out.print("Enter item name: ");
            String name = sc.nextLine();
            System.out.print("Enter price: ");
            int price = sc.nextInt();
            System.out.print("Enter quantity: ");
            int qty = sc.nextInt();
            sc.nextLine(); // clear buffer

            Item newItem = new Item(name, price, qty);
            stack.push(newItem);   // push to stack
            queue.add(newItem);    // enqueue to queue

            System.out.print("Add another item? (yes/no): ");
            choice = sc.nextLine().toLowerCase();
        } while (choice.equals("yes"));

        // Experiment with stack methods
        System.out.println("\n=== Stack Experiment ===");
        System.out.println("Peek (top item): " + stack.peek().name);
        System.out.println("Pop (remove top item): " + stack.pop().name);
        System.out.println("Now stack size: " + stack.size());

        // Display data from queue (FIFO)
        System.out.println("\n--------------------------------------------");
        System.out.printf("%-4s %-10s %-8s %-5s %-10s\n", "No", "Item", "Price", "Qty", "Subtotal");
        System.out.println("--------------------------------------------");

        int no = 1;
        int total = 0;
        for (Item item : queue) {
            int subtotal = item.getSubtotal();
            System.out.printf("%-4d %-10s %-8d %-5d %-10d\n", no++, item.name, item.price, item.qty, subtotal);
            total += subtotal;
        }

        System.out.println("--------------------------------------------");
        System.out.println("Total " + total);

        sc.close();
    }
}