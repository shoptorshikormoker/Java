public class Motorcycle extends vahicle{
    Motorcycle(String brand,int year){
        super(brand,year);
    }

    @Override
    void start() {
        IO.println("Motorcycle started.");
    }

    @Override
    void stop() {
        IO.println("Motorcycle stop.");
    }
}
