package model;

public class Expense {
    private String description;
    private double amount;
    private String date;

    public Expense(String description, double amount, String date) {
        this.description = description;
        this.amount = amount;
        this.date = date;
    }

    @Override
    public String toString() {
        return description + "," + amount + "," + date;
    }

    public static Expense fromString(String line) {
        String[] parts = line.split(",");
        return new Expense(parts[0], Double.parseDouble(parts[1]), parts[2]);
    }

    // Getters
    public String getDescription() { return description; }
    public double getAmount() { return amount; }
    public String getDate() { return date; }
}
