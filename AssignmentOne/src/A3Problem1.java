/* Write a program that asks the user to enter two integers and then outputs their sum, difference, product, and quotient.
 Your program should include error handling for division by zero.*/
// Name = Shoptorshi Kormoker Chumky,ID: 2024000000104//
void main() {
    Scanner scanner = new Scanner(System.in);
        IO.println("Enter the first number = ");
        int number1 = scanner.nextInt();
        IO.println("Enter the second number = ");
        int number2 =scanner.nextInt();
        int sum = number1 + number2;
        IO.println("sum= " + sum);
        int difference = number1 - number2;
        IO.println("Difference= " + difference);
        int product = number1*number2;
        IO.println("product = " + product);

         if(number2!=0){
             double quotient =(double)number1 / number2;
             IO.println("quotient = " + quotient);
         }
         else {
             IO.println("Division by zero not possible");
         }




    
}