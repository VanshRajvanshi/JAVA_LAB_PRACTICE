import java.util.Scanner;
class palindrome{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = sc.nextInt();
        int x = 0;
        for(int i=n;i>0;i/=10){
            x=x*10+i%10;
        }
        if(n == x){
            System.out.println("Number is a palindrome.");
        } else {
            System.out.println("Not a palindrome.");
        }
        sc.close();
    }
}