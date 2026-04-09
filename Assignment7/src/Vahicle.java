/*Vehicle – Abstraction
Create an abstract class Vehicle with fields String brand and int year, and a constructor to initialize them. Add abstract methods start() and stop(), and a non-abstract method displayInfo() to print brand and year.
Create subclasses Car, Motorcycle, and ElectricCar, each overriding start() and stop(). In Main, create objects of each subclass and call all methods.*/
abstract class vahicle{
    String brand;
    int year;
    vahicle(String brand,int year){
        this.brand = brand;
        this.year = year;
    }
    abstract void start();
    abstract void stop();
    void displayInfo(){
        IO.println("Brand " + brand + " Year " + year);
    }
}