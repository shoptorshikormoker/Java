//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Car car = new Car("Toyta",2004);

    car.start();
    car.stop();
    car.displayInfo();

    Motorcycle motorcycle = new Motorcycle("TVS",2007);

    motorcycle.start();
    motorcycle.stop();
    motorcycle.displayInfo();

    ElectricCar electricCar = new ElectricCar("Bmw",2010);
    electricCar.start();
    electricCar.stop();
    electricCar.displayInfo();

    }

