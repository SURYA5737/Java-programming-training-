
import java.util.Scanner;
import java.util.Vector;
import java.util.Stack;

public class problem29 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Vector<String> actions = new Vector<String>();
        Stack<String> stack = new Stack<String>();

        System.out.print("Enter number of actions: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter action: ");
            String action = sc.nextLine();

            actions.add(action);
            stack.push(action);
        }

        System.out.println("\nRecorded Actions: " + actions);

        if (!stack.empty()) {
            System.out.println("Recent Action: " + stack.peek());
        } else {
            System.out.println("No actions available.");
        }

        if (!stack.empty()) {
            System.out.println("Undo Action: " + stack.pop());
        } else {
            System.out.println("Nothing to undo.");
        }

        System.out.println("Stack after undo: " + stack);

        System.out.print("Enter new action: ");
        String newAction = sc.nextLine();
        stack.push(newAction);

        System.out.println("After push(): " + stack);

        System.out.print("Enter action to search: ");
        String search = sc.nextLine();

        int result = stack.search(search);

        if (result != -1) {
            System.out.println("Action found at position: " + result);
        } else {
            System.out.println("Action not found.");
        }

        if (stack.empty()) {
            System.out.println("Stack is empty.");
        } else {
            System.out.println("Stack is not empty.");
        }

        System.out.println("Final Stack: " + stack);
        System.out.println("Original Vector: " + actions);

        sc.close();
    }
}
