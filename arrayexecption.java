import java.util.*;
class arrayexecption{
    public static void main(String[]args){
        Scanner d = new Scanner(System.in);
        int n = d.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++){
            a[i]=d.nextInt();
        }
        for(int i=0;i<n;i++){
        System.out.println(a[i]);
      }
    }
}