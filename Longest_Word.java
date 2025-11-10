import java.util.Scanner;

public class Longest_Word {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String str = sc.nextLine();
        String words[] = str.split(" ");
        String l = words[0];
        for (int i = 1; i < words.length; i++) {
            if (words[i].length() > l.length()) {
                l = words[i];
            }
        }
        System.out.println("Longest word: " + l);
        sc.close();
    }
}
