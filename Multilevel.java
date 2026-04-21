class I{
    void m1(){
        System.out.println("-------good-------");
    }
}
class E extends I{
    void m2(){
        System.out.println("=====day to ======");
    }
}
class A extends E{
    void m3(){
        System.out.println("++++++everyone+++++++");
    }
}
class Multilevel{
    public static void main(){
        A s= new A();
        s.m1();
        s.m2();
        s.m3();
    }
}