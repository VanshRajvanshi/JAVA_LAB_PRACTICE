public class A2 {
    int a, b;
    A2(int a, int b){
        this.a=a;
        this.b=b;

    }
    void display(){
        System.out.println("a: "+a);
        System.out.println("b: "+b);
    }
    public static void main(String[] args) {
        A2 obj= new A2(10,20);
        obj.display();
    }
}
