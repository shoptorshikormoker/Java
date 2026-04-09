import java.sql.SQLOutput;
import java.util.Scanner;

public class ProblemOne {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your name: ");
        String name = input.next();
        System.out.println("Enter your age: ");
        int age = input.nextInt();
        System.out.println("Enter your height in feet: ");
        double height = input.nextDouble();
        System.out.println("Hello," + name + "! You are " + age + " years old and your height is " + height + "feet.");
        input.close();
    }
}

