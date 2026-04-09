import java.util.Scanner;

public class A2problem3 {
   public static void main(String[] args) {
       Scanner Input  = new Scanner(System.in);
       System.out.println("Enter the length of rectangle: ");
       double length = Input.nextDouble();

       System.out.println("Enter the width of rectangle: ");
       double width = Input.nextDouble();
       double area = length * width;
       System.out.println("The area of rectangle is " + area + " 5.7square units.");
       Input.close();


   }
}
