public class Car {

    private String code;
    private int maxCapPass;
    private Route route;


    public Car(){

    }

    public Car(int maxCapPass, Route route) {
        this.code = getRandomCode();
        this.maxCapPass = maxCapPass;
        this.route = route;
    }

    public String getCode() {
        return code;
    }

    public void setCode() {
        this.code = getRandomCode();
    }


    public String getRandomCode(){
        int randomCode;
        int range  = 9 - 0 + 1;
        String generateRandomCode="";

        for (int i = 0; i<=4;i++){
            randomCode = (int)(Math.random() * range) + 0;
            generateRandomCode = generateRandomCode + Integer.toString(randomCode);
        }

        return generateRandomCode;
    }


    public int getMaxCapPass() {
        return maxCapPass;
    }

    public Route getRoute() {
        return route;
    }

    public void setRoute(Route route) {
        this.route = route;
    }

    public void setMaxCapPass(int maxCapPass) {
        if(maxCapPass == 0){
            System.out.println("Passenger Capacity Can't be zero!");
        }else{
            this.maxCapPass = maxCapPass;
        }

    }
}
