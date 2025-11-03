public class Subscribers extends Passengers{

    // constructors
    public Subscribers(){}
    public Subscribers(String name, String ID){
        super(name, ID);
    }
    public Subscribers(String name, String ID, Car reservedCar){
        super(name, ID, reservedCar);
    }

    // methods
    @Override
    public void reserveCar(Car car) throws Exception{
        if (car.getMaxCapacityOfPassengers()<=0){
            throw new Exception ("this car does not have enough capacity");
        }
        setReservedCar(car);

        car.reserveSeat();

        // subscribes get half price:
        double cost = (car.getRoute().getTripPrice())/2;
        setTripCost(cost);

        System.out.println("The trip cost is " +getTripCost());
    }
    public void getInfo(){
        System.out.println("===============================================================");
        System.out.println("Passenger name: "+ getName());
        System.out.println("Passenger ID: "+ getID());
        if (getReservedCar() != null) {
            System.out.println("Passenger car code: " + getReservedCar().getCode());
            System.out.println("Passenger route price: " + getReservedCar().getRoute().getTripPrice());
            System.out.println("Passenger route price after discount: " + getTripCost());
        } else {
            System.out.println("No car reserved yet");
        }
        System.out.println("===============================================================");
    }
}
