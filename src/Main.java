//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner input = new Scanner(System.in);
    int selection = 0;
    List<Vehicle> rentedVehicle = new ArrayList<>();
    Vehicle car1 = new Cars();
    Vehicle bike1 = new Bikes();
    Vehicle truck1 = new Trucks();


    while (true) {
        System.out.println("=========== Vehicle Rental System ===========");
        System.out.println("Select from menu");
        System.out.println("1. Rent a Car\n2. Rent a Bike\n3. Rent a Truck\n4. View Rented Vehicles\n5. Exit");
        try {
            System.out.print("Enter your choice: ");
            selection = input.nextInt();
        } catch (Exception e) {
            input.nextLine();
        }
        if (selection == 5) {
            System.out.println("Thank you for using the Vehicle Rental System!");
            break;
        }
        switch (selection) {
            case 1:
                System.out.print("Enter Car Model: ");
                input.nextLine();
                String carModel = input.nextLine();
                System.out.print("Enter Rental Days: ");
                int days = input.nextInt();
                Vehicle car = new Cars(days, carModel);
                rentedVehicle.add(car);
                car.displayDetails();
                break;
            case 2:
                System.out.print("Enter Bike Brand: ");
                input.nextLine();
                String bikeBrand = input.nextLine();
                System.out.print("Enter Rental Hourly: ");
                int hour = input.nextInt();
                Vehicle bike = new Bikes(bikeBrand, hour);
                rentedVehicle.add(bike);
                bike.displayDetails();
                break;
            case 3:
                System.out.print("Enter Truck Type: ");
                input.nextLine();
                String truckType = input.nextLine();
                System.out.print("Enter Rental Weekly: ");
                int week = input.nextInt();
                Vehicle truck = new Trucks(truckType, week);
                rentedVehicle.add(truck);
                truck.displayDetails();
                break;
            case 4:
                displayAllRentedVehicles(rentedVehicle);
                break;
            case 5:
                break;
            default:
                System.out.println("****************************");
                System.out.print("your input not in our menu!! try age");
                System.out.println("\n****************************");

        }
    }
}

public void displayAllRentedVehicles(List<Vehicle> rentedVehicle) {
    System.out.println();
    System.out.println("Display details of all rented vehicles.");
    if (!rentedVehicle.isEmpty()) {
        for (Vehicle vehicle : rentedVehicle) {
            System.out.println(vehicle);
            //
        }
    } else System.out.println("Your list is empty!!!");
    System.out.println();
}