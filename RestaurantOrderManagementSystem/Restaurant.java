package RestaurantOrderManagementSystem;

import java.util.Scanner;
class Order {
    int orderId;
    String customerName;
    String foodName;
    double price;

    Order(int orderId, String customerName, String foodName, double price) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.foodName = foodName;
        this.price = price;
    }

    void displayOrder() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer: " + customerName);
        System.out.println("Food: " + foodName);
        System.out.println("Price: $" + price);
    }
}
class ArrayQueue {
    private static final int MAX_SIZE = 100;

    // Array ayaan ku keydiyey xogta orders-ka.
    private Order[] orders = new Order[MAX_SIZE];

    // size wuxuu sheegaa inta order ee hadda ku jirta Queue-ga.
    private int size = 0;

    // ENQUEUE
    public void enqueue(Order order) {
        if (size == MAX_SIZE) {
            System.out.println("Queue is full. Can not add a new order.");
            return;
        }

        orders[size] = order;
        size++;

    }

    // DEQUEUE
    public Order dequeue() {
        if (isEmpty()) {
            System.out.println("There are no pending orders.");
            return null;
        }

        Order removedOrder = orders[0];

        // Orders-ka haray hal boos horay urar
        for (int i = 0; i < size - 1; i++) {
            orders[i] = orders[i + 1];
        }

        size--;
        orders[size] = null;

        return removedOrder;
    }

    // PEEK
    public Order peek() {
        if (isEmpty()) {
            return null;
        }

        return orders[0];
    }

    // Eeg order-ka ugu dambeeya.
    public Order getLastOrder() {
        if (isEmpty()) {
            return null;
        }

        return orders[size - 1];
    }

    // search order by id
    public Order search(int id) {
        for (int i = 0; i < size; i++) {
            if (orders[i].orderId == id) {
                return orders[i];
            }
        }
        return null;
    }

    // COUNT number of orders
    public int count() {
        return size;
    }

    // Hubi in Queue-gu madhan yahay.
    public boolean isEmpty() {
        return size == 0;
    }

    // display all orders
    public void displayAllOrders() {
        if (isEmpty()) {
            System.out.println("No pending orders.");
            return;
        }

        System.out.println("========== PENDING ORDERS ==========");

        for (int i = 0; i < size; i++) {
            System.out.println("Order " + (i + 1));
            System.out.println("--------------------");
            orders[i].displayOrder();
        }

        System.out.println("Total pending orders: " + size);
    }

    // CLEAR all orders
    public void clear() {
        for (int i = 0; i < size; i++) {
            orders[i] = null;
        }

        size = 0;
        System.out.println("All orders have been cleared.");
    }
}
public class Restaurant {
    private static Scanner input = new Scanner(System.in);
    private static ArrayQueue queue = new ArrayQueue();
    public static void main(String[] args) {
        //add orders
        queue.enqueue(new Order(100, "Naima", "Magdonad", 10.00));
        queue.enqueue(new Order(101, "Salma", "Soor", 4.00));
        queue.enqueue(new Order(102, "Ibrahim", "Muufo", 6.00));

        int choice;

        do {
            System.out.println();
            System.out.println("   RESTAURANT ORDER MANAGEMENT SYSTEM");
            System.out.println("===================");
            System.out.println("1. Add New Order");
            System.out.println("2. Display All Orders");
            System.out.println("3. Display First Order");
            System.out.println("4. Display Last Order");
            System.out.println("5. Search Order by ID");
            System.out.println("6. Process First Order");
            System.out.println("7. Count Pending Orders");
            System.out.println("8. Display Remaining Orders");
            System.out.println("9. Clear All Orders");
            System.out.println("0. Exit");
            System.out.println("----------------------");

            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addNewOrder();
                    break;
                case 2:
                    queue.displayAllOrders();
                    break;
                case 3:
                    displayFirstOrder();
                    break;
                case 4:
                    displayLastOrder();
                    break;
                case 5:
                    searchOrder();
                    break;
                case 6:
                    processFirstOrder();
                    break;
                case 7:
                    System.out.println("Pending orders: " + queue.count());
                    break;
                case 8:
                    System.out.println("Remaining orders:");
                    queue.displayAllOrders();
                    break;
                case 9:
                    queue.clear();
                    break;
                case 0:
                    System.out.println("Thank you for using the system.");
                    break;
                default:
                    System.out.println("Invalid choice. Please select 0 to 99.");
            }

        } while (choice != 0);

        input.close();
    }

    // Method that add new ordet into queue
    public static void addNewOrder() {
        System.out.println("--- ADD NEW ORDER ---");

        int id = readInt("Enter Order ID: ");

        if (queue.search(id) != null) {
            System.out.println("This Order ID already exists.");
            return;
        }

        System.out.print("Enter Customer Name: ");
        String customer = input.nextLine();

        System.out.print("Enter Food Name: ");
        String food = input.nextLine();

        double price = readDouble("Enter Price: $");

        if (id <= 0 || customer.trim().isEmpty()
                || food.trim().isEmpty() || price < 0) {
            System.out.println("Invalid order information.");
            return;
        }

        Order newOrder = new Order(id, customer, food, price);

        // ENQUEUE ayaa order-ka ku daraya dhamaadka Queue-ga.
        queue.enqueue(newOrder);
    }

    // Method tht displays first oder
    public static void displayFirstOrder() {
        Order first = queue.peek();

        if (first == null) {
            System.out.println("No pending orders.");
        } else {
            System.out.println("\n--- FIRST ORDER ---");
            first.displayOrder();
        }
    }

    // Method that displays last oder
    public static void displayLastOrder() {
        Order last = queue.getLastOrder();

        if (last == null) {
            System.out.println("No pending orders.");
        } else {
            System.out.println("\n--- LAST ORDER ---");
            last.displayOrder();
        }
    }

    // Method that searches order
    public static void searchOrder() {
        int id = readInt("Enter Order ID to search: ");

        Order found = queue.search(id);

        if (found == null) {
            System.out.println("Order not found.");
        } else {
            System.out.println("\n--- ORDER FOUND ---");
            found.displayOrder();
        }
    }

    // Method that processes first order
    public static void processFirstOrder() {
        // DEQUEUE ayaa ka saaraya order-ka ugu horeeya.
        Order processed = queue.dequeue();

        if (processed != null) {
            System.out.println("\nOrder processed successfully!");
            processed.displayOrder();
        }
    }

    //prevent data type
    public static int readInt(String message) {
        while (true) {
            System.out.print(message);

            try {
                int number = Integer.parseInt(input.nextLine());
                return number;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    // prevent data type
    public static double readDouble(String message) {
        while (true) {
            System.out.print(message);

            try {
                return Double.parseDouble(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid price.");
            }
        }
    }
}
