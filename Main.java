import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static Scanner input = new Scanner(System.in);
    static ArrayList<Routes> routes = new ArrayList<>();
    static ArrayList<Car> cars = new ArrayList<>();
    static ArrayList<Passengers> passengers = new ArrayList<>();

    public static void main(String[] args) {
        Routes r1 = new Routes("home", "school", 8.6);
        Routes r2 = new Routes("school", "mosque", 4.9);
        Routes r3 = new Routes("library", "store", 15.6);
        routes.add(r1);
        routes.add(r2);
        routes.add(r3);

        Car c1 = new Car("F14", r1, 18);
        Car c2 = new Car("G23", r2, 9);
        Car c3 = new Car("M45", r3, 4);
        Car c4 = new Car("C67", r1, 0);
        cars.add(c1);
        cars.add(c2);
        cars.add(c3);
        cars.add(c4);


        Passengers p1 = new Subscribers("Ali", "123");
        Passengers p2 = new NonSubscribers("Norah", "678");
        Passengers p3 = new Subscribers("Layan", "345");
        passengers.add(p1);
        passengers.add(p2);
        passengers.add(p3);

        int choice;
        try {
            do {
                System.out.println("choose from the list" +
                        "\n 1. sign in as new passenger" +
                        "\n 2. reserve a car " +
                        "\n 3. get info" +
                        "\n 4. Exit");
                choice = input.nextInt();
                input.nextLine();

                switch (choice){
                    case 1:
                        signIn();
                        break;
                    case 2:
                        carReserve();
                        break;
                    case 3:
                        info();
                        break;
                    case 4:
                        System.out.println("Bye , مع السلامة ");
                        break;
                    default:
                        System.out.println("Wrong Entry, try again");
                }
            } while (choice != 4);
        } catch (InputMismatchException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }
    public static void signIn(){
        Passengers passenger;

        input.nextLine();

        System.out.println("Pleas Enter your name");
        String name = input.nextLine();
        System.out.println("Pleas Enter your ID");
        String id = input.nextLine();

        System.out.println("Are you a subscriber? (Yes/No)");
        String answer = input.nextLine();

        if (answer.equalsIgnoreCase("yes")){
            passenger = new Subscribers(name,id);
        }else{
            System.out.println("do you have a coupon? (Yes/No)");
            String coupon = input.nextLine();

            if (coupon.equalsIgnoreCase("yes")){
                passenger = new NonSubscribers(name,id, true);
            }else{
                passenger = new NonSubscribers(name,id, false);
            }
        }
        passengers.add(passenger);

        passenger.getInfo();
        System.out.println("Signed in successfully");
    }

    public static void carReserve() {
        input.nextLine();
        System.out.println("Please enter your name");
        String name = input.nextLine();

        Passengers found = findPassengerByName(name);
        if (found == null) {
            System.out.println("You are not signed in, you need to sign in to reserve a car");
            signIn();
            // return here is like break, it's to leave the method
            return;
        }

        displayCars();
        System.out.println("Please enter the code of the car you want to reserve");
        String code = input.nextLine();

        Car selected = findCarByCode(code);

        if (selected == null) {
            System.out.println("You entered a wrong car code");
            // return here is like break, it's to leave the method
            return;
        }
        try {
            found.reserveCar(selected);
            System.out.println("car reserve complete for " + found.getName());
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

    }

    public static void info(){
        input.nextLine();
        System.out.println("Please enter your name");
        String name = input.nextLine();

        Passengers found = findPassengerByName(name);
        if (found == null) {
            System.out.println("No passenger found with that name, or not signed in");
            return;
        }
        found.getInfo();
    }

    private static Passengers findPassengerByName(String name) {
        for (Passengers p : passengers) {
            if (p.getName().equalsIgnoreCase(name)) return p;
        }
        return null;
    }

    private static Car findCarByCode(String code) {
        for (Car c : cars) {
            if (c.getCode().equalsIgnoreCase(code)) return c;
        }
        return null;
    }

    private static void displayCars() {
        System.out.println("Here is the list of cars:");
        for (Car c : cars) {
            System.out.println("===============================================================");
            System.out.println("Car code: " + c.getCode());
            System.out.println("Car maximum capacity: " + c.getMaxCapacityOfPassengers());
            System.out.println("Pick up address: " + c.getRoute().getPickUpAddress());
            System.out.println("Destination address: " + c.getRoute().getDestinationAddress());
            System.out.println("Trip cost without discount: " + c.getRoute().getTripPrice());
            System.out.println("===============================================================");
        }
    }
}