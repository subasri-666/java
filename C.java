import java.util.*;
class C{
    String a;
    int b;
    C(String x,int y){
        a=x;
        b=y;
    }
    void d(){
        System.out.println("Name " +a);
        System.out.println("Age " +b);
    }
    public static void main(String[]args){
       /*Scanner h = new Scanner(System.in);
       String a = h.nextLine();
       int b = h.nextInt();*/
       C u = new C("sow",56);
       u.d();
    }
}