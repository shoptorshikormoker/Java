public class ElectricCar extends vahicle{
    ElectricCar(String brand,int year)
    {
        super(brand,year);
    }

    @Override
    void start() {
        IO.println("Electricle car is started");
    }

    @Override
    void stop() {
        IO.println("Electricle car is stop");
    }
}
