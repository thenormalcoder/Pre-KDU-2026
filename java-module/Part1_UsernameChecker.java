import java.util.Scanner;

public class Part1_UsernameChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter username: ");
        String u1 = sc.nextLine();
        System.out.print("Confirm username: ");
        String u2 = sc.nextLine();
        sc.close();

        System.out.println("Length 1: " + u1.length());
        System.out.println("Length 2: " + u2.length());
        System.out.println("Lengths match: " + (u1.length() == u2.length()));
        System.out.println("Strings match: " + u1.equals(u2));
    }
}
