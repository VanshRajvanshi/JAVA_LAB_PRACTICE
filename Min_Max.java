import java.util.Scanner;
public class Min_Max{
    public static void main(String[] args) {
        {
            Scanner sc=new Scanner(System.in);
            int x[]=new int[10];
            for(int i=0; i<10; i++){
                System.out.print("Enter element x["+i+"]: ");
                x[i]=sc.nextInt();
            }
            int min=x[0];
            int max=x[0];

            for(int i=1; i<10; i++){
                if(x[i]>max){

                    max=x[i];
                }
                if(x[i]<min){
                    min=x[i];
                }
            }
            System.out.println("Maximum: "+max);
            System.out.println("Minimum: "+min);
            sc.close();
        }
    }
}
