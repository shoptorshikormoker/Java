
//Write a Java program to calculate the sum of all even numbers from 1 to 100 using a for loop.//
void main() {
    int sum = 0;
    for (int number=1; number<=100; number++){
        if(number%2==0){
            sum = sum+number;

        }
    }
    IO.println("Sum = " + sum);
}