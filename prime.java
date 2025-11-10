import java.util.Scanner;
public class prime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = sc.nextInt();
        int c = 0;
        for(int i=n; i>=1; i--){
            if(n%i==0){
                c++;
            }
        }
        if(c == 2){
            System.out.println("Number is prime.");
        } else {
            System.out.println("Not a prime number.");
        }
        sc.close();
    }
}
