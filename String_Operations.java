import java.util.Scanner;

public class String_Operations {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s1, s2;
        System.out.println("Enter the first string:");
        s1=sc.nextLine();
        System.out.println("Enter the second string:");
        s2=sc.nextLine();

        //Substring
        String substr=s1.substring(1,3);    
        System.out.println(substr);

        //Equaltiy of string
        boolean b= s1.equals(s2);
        System.out.println(b);

        //Concatenation
        String s3=s1.concat(s2);

        System.out.println(s3);

        //Find a character in a string
        char ch=s2.charAt(2);

        System.out.println(ch);

        //Length of string s1
        int l=s1.length();

        System.out.println(l);
        
        sc.close();
    }
}
