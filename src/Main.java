import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age = input.nextInt();
        if (age < 21) {
            System.out.println("You get a wrist band.");
        } else {
            System.out.println("sorry need to be 21 or older to get a wrist band.");
        }
    }
}