class I{
    void m1(){
        System.out.println("happy");
    }
}
class E extends I{
    void m2(){
        System.out.println("hello");
    }
}
class Inheritance{
    public static void main(){
        E s= new E();
        s.m1();
        s.m2();
    }
}
