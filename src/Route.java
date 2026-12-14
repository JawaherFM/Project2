public class Route {

    private String startAddress;
    private String destAddress;
    private int distanceInKm;
    private double tripPrice;

    public Route() {
    }

    public Route(String startAddress, String destAddress,int distanceInKm) {
        this.startAddress = startAddress;
        this.destAddress = destAddress;
        this.distanceInKm =  distanceInKm;
        //this.tripPrice = ;
        setTripPrice();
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

    public int getDistanceInKm() {
        return distanceInKm;
    }

    public void setDistanceInKm(int distanceInKm) {
        this.distanceInKm = distanceInKm;
    }

    public double getTripPrice() {
        return tripPrice;
    }

    public void setTripPrice() {

        this.tripPrice = getDistanceInKm() * 4.0;

//        if (tripPrice < 0){
//            System.out.println("Trip Price Can't be Negative! ");
//        }else{
//            this.tripPrice = tripPrice;
//        }
    }


}
