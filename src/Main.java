import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        List<Passenger> passengerList = new ArrayList<>();
        Scanner input = new Scanner(System.in);

        String name = "";
        String id = "";
        String startAddress = "";
        String destinationAddress = "";
        int numPassenger = 1;

        System.out.println("*****     Welcome     *****");
        System.out.println();


        try {

            System.out.println("Please Enter Your Name: ");
            name = input.nextLine();
            System.out.println("Pleas Enter your Id: ");
            id = input.nextLine();
            System.out.println("Please Write Pick up Address: ");
            startAddress = input.nextLine();
            System.out.println("Please Write destination Address: ");
            destinationAddress = input.nextLine();
            System.out.println("How many Passenger? ");
            numPassenger = input.nextInt();




        }catch (InputMismatchException  e){
            System.out.println(e.getMessage());
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

        Route route5 = new Route(startAddress,destinationAddress,50);
        Car car5 = new Car(numPassenger,route5);
        Passenger passenger5 =new Subscribers();


        System.out.println("Are you a Subscriber ? (y/n)");
        String sub = input.next();

        if(sub.equals("y")){
            passenger5 = new Subscribers(name,id,0,car5);
            try {
                passenger5.reserveCar(car5);
            }catch (Exception e){
                System.out.println(e.getMessage());
            }
        }else if (sub.equals("n")){

            System.out.println("Do you have a Coupon? (y/n)");
            String coupon = input.next();
            if(coupon.equals("y")){
                passenger5 = new Non_Subscribers(name,id,0,car5,true);
                try {
                    passenger5.reserveCar(car5);
                }catch (Exception e){
                    System.out.println(e.getMessage());
                }
            }else{
                passenger5 = new Non_Subscribers(name,id,0,car5,false);
                try {
                    passenger5.reserveCar(car5);
                }catch (Exception e){
                    System.out.println(e.getMessage());
                }
            }

        }else{
            System.out.println("Invalid");
        }


        passenger5.display();


        System.out.println("***********************");



        Route route1 = new Route("Al-Yarmuk","Tuwaiq Academy",35);

        Route route2 = new Route("Al-Yarmuk","Al-Hamra",15);

        Route route3 = new Route("Riyadh","Makkah",1000);

        Route route4 = new Route("Makkah","Jeddah",70);


        Car car1 = new Car(0,route1);

        Car car2 = new Car(5,route2);

        Car car3 = new Car();
        car3.setRoute(route3);
        car3.setMaxCapPass(4);
        car3.setCode();

        Car car4 = new Car();
        car4.setMaxCapPass(2);
        car4.setRoute(route4);
        car4.setCode();


        Passenger passenger1 = new Subscribers("jawaher","1123340315",0,car1);

        try {
            passenger1.reserveCar(car1);

        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        //passenger1.display();
        passengerList.add(passenger1);

        Passenger passenger2 = new Non_Subscribers("j","9999932974",0,car2,true);

        try {
            passenger2.reserveCar(car2);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

        //passenger2.display();
        passengerList.add(passenger2);

        Passenger passenger3 = new Subscribers("rami","9364899543",0,car3);

        try {
            passenger3.reserveCar(car3);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        //passenger3.display();
        passengerList.add(passenger3);

        Passenger passenger4 = new Non_Subscribers("lara","0892487302",0,car4,false);

        try {
            passenger4.reserveCar(car4);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        //passenger4.display();
        passengerList.add(passenger4);


        passengerList.add(passenger5);

        System.out.println("***********************");
        System.out.println("Passenger List: ");
        for(Passenger p : passengerList){
            p.display();
            System.out.println();
        }



    }
}