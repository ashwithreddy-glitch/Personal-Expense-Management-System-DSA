import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<Expense> expenses = new ArrayList<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n1 Add Expense");
            System.out.println("2 Display Expenses");
            System.out.println("3 Search Expense");
            System.out.println("4 Sort Expenses");
            System.out.println("5 Queue Demo");
            System.out.println("6 Priority Queue Demo");
            System.out.println("7 Hashing Demo");
            System.out.println("8 Exit");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {

                case 1:

                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter amount: ");
                    int amount = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter category: ");
                    String category = sc.nextLine();

                    expenses.add(new Expense(name, amount, category));
                    break;

                case 2:

                    for (Expense e : expenses) {

                        System.out.println(e.name + " " + e.amount + " " + e.category);

                    }
                    break;

                case 3:

                    System.out.print("Enter name to search: ");
                    String key = sc.nextLine();

                    SearchExpense.search(expenses, key);
                    break;

                case 4:

                    SortExpense.sort(expenses);
                    break;

                case 5:

                    QueueDemo.showQueue();
                    break;

                case 6:

                    PriorityQueueDemo.showPriorityQueue();
                    break;

                case 7:

                    HashingDemo.showHash();
                    break;

                case 8:

                    System.exit(0);

            }
        }
    }
}