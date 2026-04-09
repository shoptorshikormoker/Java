//Write a program that prompts the user to enter three numbers and then prints out the largest number//

void main() {
    Scanner scanner = new Scanner(System.in);
    IO.println("Enter the number1: ");
    double number1 = scanner.nextDouble();
    IO.println("Enter the number2: ");
    double number2 = scanner.nextDouble();
    IO.println("Enter the number3: ");
    double number3 = scanner.nextDouble();
    double largestNumber;
    if(number1>=number2 && number1>=number3){
        largestNumber = number1;
    }
     else if(number2>=number1 && number2>=number3){
        largestNumber = number2;
    }
   else {
        largestNumber = number3;
    }
   IO.println("The largest Number =  " + largestNumber);
}