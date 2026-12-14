public abstract class Passenger {


    private String name;
    private String id;
    private double tripCost;
    private Car car;



    public Passenger(){


    }

    public Passenger(String name, String id, double tripCost, Car car) {
        this.name = name;
        setId(id);
        this.tripCost = tripCost;
        this.car = car;
    }



    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getTripCost() {
        return tripCost;
    }

    public void setTripCost(double tripCost) {
        this.tripCost = tripCost;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if(id.length() != 10){
            System.out.println("Invalid id");
        }else{
            this.id = id;
        }

    }

    public Car getCar() {
        return car;
    }

    public void setCar(Car car) {
        this.car = car;
    }


    public abstract void reserveCar(Car c) throws Exception;

    public void display(){
        System.out.println("Name: "+name+" ID: "+id+" Car code: "+car.getCode()+" Route Price: "+car.getRoute().getTripPrice()+" Trip Cost: "+tripCost);
    }




}
