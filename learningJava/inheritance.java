package learningJava;

class A{
    public A(){
        System.out.println("in the constructor of A");
    }
}
class B extends A{
    public B(){
        System.out.println("in the constructor of B");
    }
}
class C extends B{
    public C(){
        System.out.println("in the constructor of c");
    }
}
class demo{
    public static void main(String arr[]){
        C object = new C();
        System.out.println(object);
    }
}