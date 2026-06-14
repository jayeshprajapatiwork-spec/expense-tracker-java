import java.util.ArrayList;

public class ExpenseTracker {

    private ArrayList<Expense> expenses = new ArrayList<>();

    public void addExpense(Expense expense) {
        expenses.add(expense);
        System.out.println("Expense Added Successfully!");
    }

    public void viewExpenses() {

        if (expenses.isEmpty()) {
            System.out.println("No Expenses Found.");
            return;
        }

        for (Expense expense : expenses) {
            System.out.println(expense);
        }
    }

    public void deleteExpense(int id) {

        for (Expense expense : expenses) {

            if (expense.getId() == id) {
                expenses.remove(expense);
                System.out.println("Expense Deleted Successfully!");
                return;
            }
        }

        System.out.println("Expense Not Found.");
    }

    public void calculateTotalExpense() {

        double total = 0;

        for (Expense expense : expenses) {
            total += expense.getAmount();
        }

        System.out.println("Total Spending: ₹" + total);
    }

    public void filterByCategory(String category) {

        boolean found = false;

        for (Expense expense : expenses) {

            if (expense.getCategory().equalsIgnoreCase(category)) {
                System.out.println(expense);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Expenses Found in this Category.");
        }
    }
}