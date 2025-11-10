import java.util.Scanner;
public class First_Letter_Capital {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String str = sc.nextLine();
        char fc=str.charAt(0);
        if(fc>='a' && fc<='z'){
            fc=(char)(fc-32);
        }
        String x=fc+str.substring(1);
        System.out.println("Result: "+x);
        sc.close();
    }
}
