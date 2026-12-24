import java.util.Random;
import java.util.Scanner;
public class problem15 {
    static int computer_choice() {
        Random r = new Random();
        return r.nextInt(3);
    }
    static String getchoice(int choice) {
        if (choice == 0) {
            return "rock";
        } else if (choice == 1) {
            return "paper";
        } else {
            return "scissor";
        }
    }
    static void findwinner(int user, int computer) {
        if (user == computer) {
            System.out.println("It's a draw");
        } else if ((user == 0 && computer == 2) || (user == 1 && computer == 0) || (user == 2 && computer == 1)) {
            System.out.println("You win");
        } else {
            System.out.println("Computer wins");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("0 - rock");
        System.out.println("1 - paper");
        System.out.println("2 - scissor");
        System.out.print("Enter your choice: ");
        int user = sc.nextInt();
        if (user < 0 || user > 2) {
            System.out.println("Invalid choice! Please enter 0, 1, or 2.");
        } else {
            int computer = computer_choice();
            System.out.println("You chose: " + getchoice(user));
            System.out.println("Computer chose: " + getchoice(computer));
            findwinner(user, computer);
        }
        sc.close();
    }
}