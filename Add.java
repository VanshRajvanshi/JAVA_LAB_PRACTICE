import java.util.Scanner;
class Add{
    public static void main(String agrs[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter two numbers:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        Add obj=new Add();
        System.out.println("Sum ="+obj.Sum(a,b));
        sc.close();
    }
    int Sum(int a, int b){
        return a+b;
    }
}