/*class Ad{
    int a ;
    Ad(int i){
        a=i;
    }
    Ad inc(){
        Ad b = new Ad(a+2);
        return b;
    }
}
class retun{
    public static void main(String[] args){
        Ad a1 = new Ad( 2);
        Ad a2;
        a2=a1.inc();
        System.out.println(a1.a);
        System.out.println(a2.a);
    }
}*/
class M{
    int a,b;
    M(int i,int j){
        a = i;
        b = j;
    }
    M dd(){
        M f = new M(a+2,b+3);
        return f;
    }
}
class retun{
    public static void main(String[]args){
        M a1 = new M(3,7);
        M p;
        p = a1.dd();
        System.out.println(a1.a);
        System.out.println(a1.b);
        System.out.println(p.a);
        System.out.println(p.b);
    }
}
