public class Route {

    private String startAddress;
    private String destAddress;
    private double tripPrice;

    public Route() {
    }

    public Route(String startAddress, String destAddress,double tripPrice) {
        this.startAddress = startAddress;
        this.destAddress = destAddress;
        this.tripPrice = tripPrice;
    }


    public String getStartAddress() {
        return startAddress;
    }

    public void setStartAddress(String startAddress) {
        this.startAddress = startAddress;
    }

    public String getDestAddress() {
        return destAddress;
    }

    public void setDestAddress(String destAddress) {
        this.destAddress = destAddress;
    }

    public double getTripPrice() {
        return tripPrice;
    }

    public void setTripPrice(double tripPrice) {
        if (tripPrice < 0){
            System.out.println("Trip Price Can't be Negative! ");
        }else{
            this.tripPrice = tripPrice;
        }
    }
}
