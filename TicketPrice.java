import java.util.*;
public class TicketPrice {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your age");
        int a=sc.nextInt();
        System.out.println("Do you have a membership of the theatre:\nY for yes\nN for no");
        char mem=sc.next().charAt(0);
        int p;
        if(a<12){
            p=5;
        }
        else if(a>=65){
            p=7;
        }
        else{
            p=10;
            
        }
        if(mem == 'Y' || mem == 'y'){
            p-=2;
        }
        System.out.println("Final ticket price is:"+p+"$");
        sc.close();
    }
}
