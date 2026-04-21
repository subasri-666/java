import java.util.*;
public class A {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String a = s.nextLine();
        String r = "";
        for( int i = a.length()-1;i>=0;i--){
            r = r + a.charAt(i);
        }
        System.out.println("reversed "+ r);
    }
}