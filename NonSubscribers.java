public class NonSubscribers extends Passengers{

    // data
    private boolean coupon;
    // constructors
    public NonSubscribers(){}
    public NonSubscribers(String name, String ID){
        super(name, ID);
    }
    public NonSubscribers(String name, String ID, boolean coupon){
        super(name, ID);
        this.coupon=coupon;
    }
    public NonSubscribers(String name, String ID, Car reservedCar, boolean coupon){
        super(name, ID, reservedCar);
        this.coupon=coupon;
    }

    // getters
    public boolean isCoupon() {return coupon;}

    // setters
    public void setCoupon(boolean coupon) {this.coupon = coupon;}

    // methods
    @Override
    public void reserveCar(Car car) throws Exception {
        if (car.getMaxCapacityOfPassengers()<=0){
            throw new Exception ("this car does not have enough capacity");
        }
        setReservedCar(car);

        car.reserveSeat();

        double cost = car.getRoute().getTripPrice();

        // non subscribes get 10% discount if they have coupon
        if(isCoupon()){
            double discount = (cost*10)/100;
            cost = cost-discount;
        }

        setTripCost(cost);

        System.out.println("The trip cost is " +getTripCost());
    }
    public void getInfo(){
        System.out.println("===============================================================");
        System.out.println("Passenger name: "+ getName());
        System.out.println("Passenger ID: "+ getID());
        System.out.println("Passenger has coupon: "+ isCoupon());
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
