package oops;
interface sampleInterface{
    void meth1();
    void meth2();
}
interface sampleInterface2 extends sampleInterface{
    void meth3();
    void meth4();
}
class MySampleClass implements sampleInterface2{
    public void meth1(){
        System.out.println("Meth 1");
    }
    public void meth2(){
        System.out.println("Meth 2");
    }
    public void meth3() {
        System.out.println("meth3");
    }
    public void meth4() {
        System.out.println("meth4");
    }
}
public class inheritenceininterfaces {
    public static void main(String[] args) {
        MySampleClass mc = new MySampleClass();
        mc.meth1();
        mc.meth2();
        mc.meth3();
        mc.meth4();
    }
}
