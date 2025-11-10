import java.util.Scanner;

public class LoginSystem {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int correctPass = 4545;
        int att = 0;
        boolean logIn = false;

        while (att < 3 && !logIn) {
            System.out.print("Enter password: ");
            int enteredPass = sc.nextInt();

            if (enteredPass == correctPass) {
                System.out.println("Access granted!");
                logIn = true;
            } else {
                att++;
                if (att < 3) {
                    System.out.println("Incorrect password. " + (3 - att) + " attempts remaining.");
                }
            }
        }

        if (!logIn) {
            System.out.println("Access denied. You are locked out.");
        }

        sc.close();
    }
}