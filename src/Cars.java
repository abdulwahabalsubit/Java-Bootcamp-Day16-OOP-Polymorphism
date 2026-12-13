import java.util.Arrays;
import java.util.List;

public class Cars implements Vehicle {
    private final double price = 50;
    private int days;
    private String model;

    //    private List<String> model = Arrays.asList("Toyota", "Hyundai", "Nissan", "Honda", "Ford");
    public Cars() {
    }

    public Cars(int days, String model) {
        this.days = days;
        this.model = model;
    }

    public int getDays() {
        return days;
    }

    public void setDays(int days) {
        this.days = days;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public double calculateREntalCost() {
        double total = price * days;

        return total;
    }

    @Override
    public void displayDetails() {
        String result = "";
        result += "\n=== Rental Details ===\n" + "\nCar Model: " + model + "\nDaily Rental Rate: $" + price + "\nRental Cost: $" + calculateREntalCost() + "\n";
        System.out.println(result);
    }

    @Override
    public String toString() {
        return "Cars{" + "model='" + model+ '\'' + ", price=" + price + ", days=" + days  + '}';
    }
}
