class x{
    void display(){
        System.out.println("Class X");
    }
}
class Y extends x{
    void show(){
        System.out.println("Class Y");
    }
}
public class Z extends Y {
    void print(){
        System.out.println("Class Z");
    }
    public static void main(String[] args) {
        Z obj= new Z();
        obj.display();
        obj.show();
        obj.print();
    }
    
}
