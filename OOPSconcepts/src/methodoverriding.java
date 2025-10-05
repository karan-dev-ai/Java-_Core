class A{
    public int a;
    public int karan(){
        return 5;
    }
    public void meth2(){
        System.out.println("meth2 of class A");
    }
}
class B extends A{
    @Override
    public void meth2(){
        System.out.println("meth2 of class B");
    }
    public void meth3(){
        System.out.println("meth3 of class B");
    }
}
public class methodoverriding {
    public static void main(String[] args) {
        A a=new A();
        B b=new B();
        a.meth2();
        b.meth2();
    }
}
