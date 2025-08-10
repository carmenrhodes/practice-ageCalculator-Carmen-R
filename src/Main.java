import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Please enter your age:");
        byte age = scanner.nextByte();

        int yearsLeft = 100 - age;
        System.out.println("You have " + yearsLeft + " until you are 100.");
    }
}