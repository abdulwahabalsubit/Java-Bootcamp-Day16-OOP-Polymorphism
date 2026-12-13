import java.util.Arrays;
import java.util.List;

public class Bikes implements Vehicle {
    private final double price = 10;
    private String brand;
    private int hour;

    public Bikes() {
    }

    public Bikes(String brand, int hour) {
        this.brand = brand;
        this.hour = hour;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getHour() {
        return hour;
    }

    public void setHour(int hour) {
        this.hour = hour;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public double calculateREntalCost() {
        double total = price * hour;
        return total;
    }

    @Override
    public void displayDetails() {
        String result = "";
        result += "\n=== Rental Details ===\n" + "\nBike Brand: " + brand + "\nHourly Rental Rate: $" + price + "\nRental Cost: $" + calculateREntalCost() + "\n";
        System.out.println(result);
    }

    @Override
    public String toString() {
        return "Bikes{" + "brand='" + brand + '\'' + ", price=" + price + ", hour=" + hour + '}';
    }
}

