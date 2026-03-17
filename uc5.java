import java.util.Scanner;
import java.util.Stack;

public class uc5 {

    public static void main(String[] args) {

        // Create Scanner for input
        Scanner scanner = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        // Create a stack
        Stack<Character> stack = new Stack<>();

        // Push all characters into the stack
        for (int i = 0; i < input.length(); i++) {
            stack.push(input.charAt(i));
        }

        // Pop characters and build reversed string
        String reversed = "";

        while (!stack.isEmpty()) {
            reversed = reversed + stack.pop();
        }

        // Compare original and reversed string
        if (input.equals(reversed)) {
            System.out.println("The entered string \"" + input + "\" is a Palindrome.");
        } else {
            System.out.println("The entered string \"" + input + "\" is NOT a Palindrome.");
        }

        // Close scanner
        scanner.close();
    }
}