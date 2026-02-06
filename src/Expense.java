class Expense extends Record {
    int amount;
    String category;

    Expense(String name, int amount, String category) {
        super(name);
        this.amount = amount;
        this.category = category;
    }

    @Override
    void printRow() {
        // overridden for concept demonstration
    }
}
