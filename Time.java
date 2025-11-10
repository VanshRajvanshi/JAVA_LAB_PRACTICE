import java.util.Scanner;
public class Time {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter an hour 0-24");
        int a=sc.nextInt();
        if(a>=0 && a<12){
            System.out.println("Good morning");
        }
        else if(a>=12 && a<18){
            System.out.println("Good Afternoon");
        }
        else if(a>=18 && a<24){
            System.out.println("Good Evening");
        }
        else{
            System.out.println("Time out of range");
        }
        sc.close();
    }
}
