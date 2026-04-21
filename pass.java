import java.util.*;
class pass{
    public static void main(String[]args){
        Scanner s = new Scanner(System.in);
        String  password = s.nextLine();
        String n = "Welcom";
        if(password.equals(n)){
            System.out.println("password is correct");
        }
        else{
            System.out.println("not correct");
        }
    }
}