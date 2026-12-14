public class Non_Subscribers extends Passenger {

    private boolean discountCoupon = false ;


    public Non_Subscribers() {
    }


    public Non_Subscribers(String name, String id, double tripCost, Car reservedCar, boolean discountCoupon) {
        super(name, id, tripCost, reservedCar);
        this.discountCoupon = discountCoupon;
    }

    public boolean isDiscountCoupon() {
        return discountCoupon;
    }

    public void setDiscountCoupon(boolean discountCoupon) {
        this.discountCoupon = discountCoupon;
    }

    @Override
    public void reserveCar(Car c) throws Exception {


        if(c.getMaxCapPass() == 0){
            throw new Exception("Passenger Capacity Can't be zero!");
        }else{
            if(discountCoupon){
                super.setTripCost(c.getRoute().getTripPrice() - (c.getRoute().getTripPrice() * 0.1));
            }else {
                super.setTripCost(c.getRoute().getTripPrice());
            }
        }
    }


    @Override
    public void display() {
        System.out.println("Non-Subscriber Passenger:");
        super.display();
    }
}
