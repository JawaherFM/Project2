public class Subscribers extends  Passenger{


    public Subscribers() {
    }

    public Subscribers(String name, String id, double tripCost, Car reservedCar) {
        super(name, id, tripCost, reservedCar);
    }

    @Override
    public void reserveCar(Car c) throws Exception {

            if(c.getMaxCapPass() == 0){
                throw new Exception("Passenger Capacity Can't be zero!");
            }else{
                super.setTripCost(c.getRoute().getTripPrice() - (  c.getRoute().getTripPrice() * 0.5 ));
            }

//        System.out.println("Done successfully");
//        System.out.println(getTripCost());
    }



    @Override
    public void display() {
        System.out.println("Subscriber Passenger:");
        super.display();
    }
}
