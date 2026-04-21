import java.util.*;
class N{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
         for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            int count = 0;

            for (int j = 0; j < str.length(); j++) {
                if (ch == str.charAt(j)) {
                    count++;
                }
            }

            boolean found = false;
            for (int k = 0; k < i; k++) {
                if (str.charAt(k) == ch) {
                    found = true;
                    break;
                }
            }

            if(!found) {
                System.out.println(ch + "-" + count);
            }
        }
    }
}