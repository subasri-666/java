class O{
    public int sum(int a,int b){
        return(a+b);
    }
    public int sum(int c){
        return (int)(c+50);
    }
    public class Overloading{
        public static void main(String[]args){
            O d = new O();
            System.out.println(+d.sum(6,8));
            System.out.println(+d.sum(9));
        }
    }
}