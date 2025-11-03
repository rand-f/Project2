public abstract class Passengers {

    // data
    private String name;
    private String ID;
    private Car reservedCar;
    private double tripCost;

    public Passengers(){}
    public Passengers(String name, String ID){
        this.name=name;
        this.ID=ID;
    }
    public Passengers(String name, String ID, Car reservedCar){
        this.name=name;
        this.ID=ID;
        this.reservedCar=reservedCar;
    }

    // getters
    public String getName() {return name;}

    public String getID() {return ID;}

    public Car getReservedCar() {return reservedCar;}

    public double getTripCost() {return tripCost;}

    // setters
    public void setName(String name) {this.name = name;}

    public void setID(String ID) {this.ID = ID;}

    public void setReservedCar(Car reservedCar) {this.reservedCar = reservedCar;}

    public void setTripCost(double tripCost) {this.tripCost = tripCost;}

    // methods
    public abstract void reserveCar(Car car) throws Exception;
    public abstract void getInfo();
}
