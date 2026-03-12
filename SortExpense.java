import java.util.ArrayList;
import java.util.Collections;

public class SortExpense {

    public static void sort(ArrayList<Expense> expenses) {

        Collections.sort(expenses, (a, b) -> a.amount - b.amount);

        System.out.println("Expenses Sorted by Amount:");

        for (Expense e : expenses) {

            System.out.println(e.name + " " + e.amount + " " + e.category);

        }
    }
}