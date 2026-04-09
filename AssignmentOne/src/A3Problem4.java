// Write a program that prompts the user to enter a temperature in Fahrenheit and then convert that temperature to Celsius. Formula is: Celsius = (Fahrenheit * 32) * 5 / 9;
void main() {
    double Celsius=0;
    Scanner scanner = new Scanner(System.in);
    IO.println("Enter a temperature in Fahrenheit: ");
    double Fahrenheit = scanner.nextDouble();
    //Celsius calculate givn formula//
     Celsius = (Fahrenheit*32) * 5/9;
    IO.println("Temperature is " + Celsius);
    //Celsius calculate correct formula//
     Celsius = (Fahrenheit - 32) * 5/9;
    IO.println("Temperature is " + Celsius);

}