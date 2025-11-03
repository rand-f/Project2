public class Car {

    // data
    private String code;
    private Routes route;
    private int maxCapacityOfPassengers;

    // constructors
    public Car(){}
    public Car(String code, Routes route, int maxCapacityOfPassengers){
        this.code=code;
        this.route=route;
        this.maxCapacityOfPassengers=maxCapacityOfPassengers;
    }

    // getters
    public String getCode() {return code;}

    public Routes getRoute() {return route;}

    public int getMaxCapacityOfPassengers()
    {return maxCapacityOfPassengers;}


    // setters
    public void setRoute(Routes route) {this.route = route;}

    public void setCode(String code) {this.code = code;}

    public void setMaxCapacityOfPassengers(int maxCapacityOfPassengers)
    {this.maxCapacityOfPassengers = maxCapacityOfPassengers;}

    // I made this method (extra)
    public void reserveSeat() throws Exception {
        if (maxCapacityOfPassengers <= 0)
            throw new Exception("this car has no available seats");
        maxCapacityOfPassengers--;
    }

    @Override
    public String toString() {
        return ("Car [Code: "+ code+", Capacity: "+ maxCapacityOfPassengers+",\n "+route.toString());
    }
}
