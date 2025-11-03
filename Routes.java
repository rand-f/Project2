public class Routes {

    // data
    private String pickUpAddress;
    private String destinationAddress;
    private double tripPrice;

    // constructor
    public Routes(){}
    public Routes(String pickUpAddress, String destinationAddress, double tripPrice){
        this.pickUpAddress=pickUpAddress;
        this.destinationAddress=destinationAddress;
        // useing setter to check exception
        setTripPrice(tripPrice);
    }

    // getters
    public String getPickUpAddress()
    {return pickUpAddress;}

    public String getDestinationAddress()
    {return destinationAddress;}

    public double getTripPrice()
    {return tripPrice;}

    // setters
    public void setPickUpAddress(String pickUpAddress)
    {this.pickUpAddress = pickUpAddress;}

    public void setDestinationAddress(String destinationAddress)
    {this.destinationAddress = destinationAddress;}

    public void setTripPrice(double tripPrice) {
        if (tripPrice < 0) {
            throw new IllegalArgumentException("Trip price cannot be negative");
        }
        this.tripPrice = tripPrice;
    }

    @Override
    public String toString() {
        return ("Route [From: "+ pickUpAddress+", To: "+destinationAddress+", Price: "+tripPrice+ "]");
    }
}

