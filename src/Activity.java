class Activity extends Record {
    int hours;
    int rating;

    Activity(String name, int hours, int rating) {
        super(name);
        this.hours = hours;
        this.rating = rating;
    }

    @Override
    void printRow() {
        System.out.println("| " + name + " | " + hours + " | " + rating + " | " + time + " |");
    }
}
