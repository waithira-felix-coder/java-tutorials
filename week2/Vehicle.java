package week2;
//Abstraction = a technique of hiding internal details and showing functionalities.
public class Vehicle {
    public void startEngine(){
        System.out.println("Engine started");
    }
}

public class car extends Vehicle{
    private String color;

    public  Car(String color){
        String color = color;
        this.color = color;
    }
    public void printDetails(){
        System.out.print("Car color: " + this.color);
    }

    public static void main(String[] args){
        Car car = new Car("White");

        car.printDetails();
        car.startEngine();
    }
}
