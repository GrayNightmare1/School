//jacob.murray@malad.us
//For Software Development 1 assignment 3.4
//This program catches errors that would normally crash the program and allows it to continue running
public class CatchErrors {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3};
        try {
            System.out.println(numbers[5]);
        }
        //Catches the error before the program crashes
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Index out of bounds");
        }
        System.out.println("The program continues here without crashing.");
        try {
            System.out.println(3/0);
        }
        //Catches the error before the program crashes
        catch (ArithmeticException e) {
            System.out.println("Error: Division by zero");
        }
        System.out.println("The program ends without crashing.");
    }
}