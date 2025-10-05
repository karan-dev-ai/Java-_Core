abstract class Parent2 {
    public Parent2() {
        System.out.println("Mai Base2 ka constructor hoon");
    }
    public void sayHello() {
        System.out.println("Hello World");
    }
    abstract public void greet();
    abstract public void greet2();
}
class Child2 extends Parent2 {
    @Override
    public void greet(){
        System.out.println("Good Morning");
    }
    @Override
    public void greet2(){
        System.out.println("Bad Morning");
    }
}
abstract class Child3 extends Parent2 {
    public void th() {
        System.out.println("Shubh Sakal");
    }
}
public class abstractclasses {
    public static void main(String[] args) {
//Parent2 p=new Parent2();
// Ye nahi krr sakte kyuki yeh ek abstract class hai jisko apan object banaake instantiate nahi krr sakte
        Child2 c=new Child2();
        //Child 3=new Child3(); ye bhi ek abstract class hai isliye error throw karega

    }
}
