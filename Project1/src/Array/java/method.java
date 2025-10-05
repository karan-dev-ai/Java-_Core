package Array.java;
public class method {
    static int logic(int x, int y){
        int z;
        if(x>y){
            z=x+y;
    }
        else {
            z=(x+y)*5;
        }
    return z;}
    public static void main(String[] args) {
        int a=5;
    int b=7;
    int c;
    // Method invocation using object creation
        method obj=new method();
        c=obj.logic(a,b);
        System.out.println(c);
        int a1=3;
        int b1=2;
        int c1;
        c1=obj.logic(a1,b1);
        System.out.println(c1);
    }
}
