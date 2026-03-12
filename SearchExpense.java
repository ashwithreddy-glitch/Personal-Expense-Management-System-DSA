import java.util.ArrayList;

public class SearchExpense {

    public static void search(ArrayList<Expense> expenses, String key) {

        for (Expense e : expenses) {

            if (e.name.equalsIgnoreCase(key)) {

                System.out.println("Expense Found");
                System.out.println(e.name + " " + e.amount + " " + e.category);
                return;

            }
        }

        System.out.println("Expense Not Found");
    }
}