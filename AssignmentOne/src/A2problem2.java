import java.util.Scanner;

public class A2problem2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your name: ");
        String name = input.nextLine();
        System.out.println("Enter your birthyear: ");
        int birthyear = input.nextInt();
        int currentYear =2025;

        int age = currentYear - birthyear;
        System.out.println("Hello, " + name +"! Your birth year is " + birthyear +   " you are " + age + " years old");
        input.close();

    }
}
