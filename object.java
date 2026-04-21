class A{
    int a;
    int b;
    A(int x ,int y)
    {
        a=x;
        b=y;
    }
    void sum(A d1){
        int sum1 = d1.a+d1.b;
        System.out.println("sum of "+sum1);
    }
}
public class object{
    public static void main(String[]args){
        A d = new A(90,876);
        d.sum(d);
    }
}