public class Car extends vahicle {
    Car(String brand,int year){
        super(brand,year);
    }

    void start(){
        IO.println("Car started.");
    }
    void stop(){
        IO.println("Car stop. ");
    }
}
