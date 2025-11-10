class A3{
    void display(){
        System.out.println("Class A");
    }

}
class B2 extends A3{
   void show(){
        System.out.println("Class B");
    }
    public static void main(String [] args) {
        B2 ob = new B2();
        ob.show();
        ob.display();
    }
}