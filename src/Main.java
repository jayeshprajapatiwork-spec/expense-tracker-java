import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ExpenseTracker tracker = new ExpenseTracker();

        int choice;

        do {

            System.out.println("\n===== Expense Tracker =====");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Delete Expense");
            System.out.println("4. Calculate Total Spending");
            System.out.println("5. Filter By Category");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();

                    System.out.print("Enter Description: ");
                    String description = sc.nextLine();

                    System.out.print("Enter Amount: ");
                    double amount = sc.nextDouble();

                    tracker.addExpense(
                            new Expense(id, category, description, amount));

                    break;

                case 2:
                    tracker.viewExpenses();
                    break;

                case 3:

                    System.out.print("Enter Expense ID to Delete: ");
                    int deleteId = sc.nextInt();

                    tracker.deleteExpense(deleteId);
                    break;

                case 4:
                    tracker.calculateTotalExpense();
                    break;

                case 5:

                    sc.nextLine();

                    System.out.print("Enter Category: ");
                    String filterCategory = sc.nextLine();

                    tracker.filterByCategory(filterCategory);
                    break;

                case 6:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}