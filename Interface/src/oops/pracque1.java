package oops;
abstract class Pen{
    abstract void write();
    abstract void refill();
}
class FountainPen extends Pen{
    void write(){
        System.out.println("write");
    }
    void refill(){
        System.out.println("refill");
    }
    void ChangeNip(){
        System.out.println("Nip Change");
    }
}
public class pracque1 {
    public static void main(String[] args) {
FountainPen fountainPen = new FountainPen();
fountainPen.write();
fountainPen.refill();
fountainPen.ChangeNip();
    }
}
