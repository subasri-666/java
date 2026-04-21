class PAR{
    int a,b;
    PAR(int x,int y){
        a=x;
        b=y;
    }
    void d(){
        System.out.println(a+ " " +b);
    }
    public static void main(){
        PAR a= new PAR(10,23);
        a.d();
    }
}