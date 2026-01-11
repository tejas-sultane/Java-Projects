import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int myNumber = (int)(Math.random() * 100) + 1;
        int userNumber;

        do {
            System.out.println("Guess my number (1-100) : ");
            userNumber = sc.nextInt();

            if (userNumber == myNumber) {
                System.out.println("WOOHOO .. CORRECT NUMBER!!!");
                break;
            } else if (userNumber > myNumber) {
                System.out.println("Your Number is Too Large");
            } else {
                System.out.println("Your Number Is Too Small");
            }
        } while (true);

        System.out.println("My number was: " + myNumber);
        sc.close();
    }
}
