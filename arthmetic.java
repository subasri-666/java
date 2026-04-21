import java.util.*;
class arthmetic{
    public static void main(String[]args){
      Scanner d = new Scanner(System.in);
      try{
      int a = d.nextInt();
      int b = d.nextInt();
      System.out.println(a/b);
    }
    catch(ArithmeticException r){
        System.out.println("not found");
    }
    catch(Exception u){
        System.out.println("only in number");
    }
    System.out.println("*********** thank you *************");

    }
}