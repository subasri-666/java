class F{
    String a;
    String b;
    int c;
    F(String x,String y,int z){
      a=x;
      b=y;
      c=z;
    }
    void d(){
        System.out.println("Name "+a);
        System.out.println("DES "+b);
        System.out.println("Salary "+c);
    }
    public static void main(){
        F u = new F("sow","it",990000);
       
        u.d();
       
    }
}