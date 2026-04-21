class A{
    void d(){
        System.out.println("rrrrr");
    }
}
class S extends A{
    void v(){
        System.out.println("ooooo");
    }
}
class B extends A{
    void f(){
        System.out.println("ppppp");
    }
}
class Hierarchical{
    public static void main(String[]args){
        B s = new B();
        S g= new S();
        
    }
}