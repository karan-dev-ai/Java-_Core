class Phone{
    public void greet(){
        System.out.println("hello");
    }
    public void on(){
        System.out.println("Turning on Phone...");
    }
}
class Smartphone extends Phone{
    public void swagat(){
        System.out.println("swagat");
    }
    public void on(){
        System.out.println("Turning on Smartphone...");
    }
}
public class dynamicmethoddispatch {
    public static void main(String[] args) {
//        Phone one=new Phone();
//        Smartphone two=new Smartphone();
//        one.name();
        Phone obj=new Smartphone();//Ye allowed hai prr reference jo lete hai voh parent ya super class ka hi lena padta hai aur aisa karke bss super class ke method hi call kar payenge
        //Smartphone obj2=new Phone();//ye allowed nahi hai
        obj.greet();
        obj.on();
       // obj.swagat();//Ye not allowed hai
    }
}
