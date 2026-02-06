import java.time.LocalTime;

class Record {
    String name;
    LocalTime time;

    Record(String name) {
        this.name = name;
        this.time = LocalTime.now();
    }

    void printRow() {
        // overridden in child classes
    }
}
