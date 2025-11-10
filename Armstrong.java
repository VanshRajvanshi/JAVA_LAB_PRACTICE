import java.util.Scanner;
public class Armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = sc.nextInt();
        int c = 0;
        int s = 0;
        for (int i=n;i>0;i/=10){
            c++;
        }    
        for(int i=n;i>0;i/=10){
            s+= Math.pow(i % 10, c);
        }
        if(n == s){
            System.out.println("Number is an Armstrong number.");
        } else {
            System.out.println("Not an Armstrong number.");
        }
        sc.close();
    }
}
