import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

class Expense {

    private int expenseId;
    private String expenseName;
    private String category;
    private double amount;

    public Expense(int expenseId, String expenseName,
                   String category, double amount) {

        this.expenseId = expenseId;
        this.expenseName = expenseName;
        this.category = category;
        this.amount = amount;
    }

    public int getExpenseId() {
        return expenseId;
    }

    public String getExpenseName() {
        return expenseName;
    }

    public String getCategory() {
        return category;
    }

    public double getAmount() {
        return amount;
    }

    public void setExpenseName(String expenseName) {
        this.expenseName = expenseName;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void displayExpense() {
        System.out.println("ID : " + expenseId);
        System.out.println("Name : " + expenseName);
        System.out.println("Category : " + category);
        System.out.println("Amount : ₹" + amount);
        System.out.println("----------------------------");
    }
}

public class ExpenseTracker {

    static ArrayList<Expense> expenses = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static int idCounter = 1;

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n========== EXPENSE TRACKER ==========");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Edit Expense");
            System.out.println("4. Delete Expense");
            System.out.println("5. Total Spending");
            System.out.println("6. Category-wise Summary");
            System.out.println("7. Exit");
            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addExpense();
                    break;

                case 2:
                    viewExpenses();
                    break;

                case 3:
                    editExpense();
                    break;

                case 4:
                    deleteExpense();
                    break;

                case 5:
                    totalSpending();
                    break;

                case 6:
                    categorySummary();
                    break;

                case 7:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 7);
    }

    public static void addExpense() {

        sc.nextLine();

        System.out.print("Enter Expense Name : ");
        String name = sc.nextLine();

        System.out.print("Enter Category : ");
        String category = sc.nextLine();

        System.out.print("Enter Amount : ");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("Amount must be positive.");
            return;
        }

        Expense e = new Expense(
                idCounter++,
                name,
                category,
                amount);

        expenses.add(e);

        System.out.println("Expense Added Successfully!");
    }

    public static void viewExpenses() {

        if (expenses.isEmpty()) {
            System.out.println("No Expenses Found.");
            return;
        }

        for (Expense e : expenses) {
            e.displayExpense();
        }
    }

    public static void editExpense() {

        System.out.print("Enter Expense ID to Edit : ");
        int id = sc.nextInt();

        for (Expense e : expenses) {

            if (e.getExpenseId() == id) {

                sc.nextLine();

                System.out.print("Enter New Name : ");
                String name = sc.nextLine();

                System.out.print("Enter New Category : ");
                String category = sc.nextLine();

                System.out.print("Enter New Amount : ");
                double amount = sc.nextDouble();

                e.setExpenseName(name);
                e.setCategory(category);
                e.setAmount(amount);

                System.out.println("Expense Updated Successfully!");
                return;
            }
        }

        System.out.println("Expense ID Not Found.");
    }

    public static void deleteExpense() {

        System.out.print("Enter Expense ID to Delete : ");
        int id = sc.nextInt();

        for (int i = 0; i < expenses.size(); i++) {

            if (expenses.get(i).getExpenseId() == id) {

                expenses.remove(i);

                System.out.println("Expense Deleted Successfully!");
                return;
            }
        }

        System.out.println("Expense ID Not Found.");
    }

    public static void totalSpending() {

        double total = 0;

        for (Expense e : expenses) {
            total += e.getAmount();
        }

        System.out.println("Total Spending = ₹" + total);
    }

    public static void categorySummary() {

        HashMap<String, Double> summary = new HashMap<>();

        for (Expense e : expenses) {

            String category = e.getCategory();

            summary.put(
                    category,
                    summary.getOrDefault(category, 0.0)
                            + e.getAmount()
            );
        }

        System.out.println("\n===== Category-wise Summary =====");

        for (String category : summary.keySet()) {

            System.out.println(
                    category + " : ₹" + summary.get(category)
            );
        }
    }
}