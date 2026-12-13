public class Trucks implements Vehicle {
    private final double price = 500;
    private String type;
    private int week;

    public Trucks() {
    }

    public Trucks(String type, int week) {
        this.type = type;
        this.week = week;
    }

    public double getPrice() {
        return price;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getWeek() {
        return week;
    }

    public void setWeek(int week) {
        this.week = week;
    }

    @Override
    public double calculateREntalCost() {
        double total = price * week;
        return total;
    }

    @Override
    public void displayDetails() {
        String result = "";
        result += "\n=== Rental Details ===\n" + "\nTruck Type: " + type + "\nWeekly Rental Rate: $" + price + "\nRental Cost: $" + calculateREntalCost() + "\n";
        System.out.println(result);
    }

    @Override
    public String toString() {
        return "Trucks{" + "type='" + type + '\'' + ", price=" + price + ", week=" + week + '}';

    }
}


