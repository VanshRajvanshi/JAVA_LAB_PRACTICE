import java.util.Scanner;

public class CompareString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string");
        String s1=sc.nextLine();
        System.out.println("Enter a string");
        String s2=sc.nextLine();
        if (s1.equals(s2)){
            System.out.println(s1.toUpperCase());
            System.out.println(s2.toLowerCase());
        }
        else{
            System.out.println("Not equal string");
        }
        sc.close();
    }
    
}
