class Base1 {
    Base1() {
        System.out.println("I am a Constructor.");
    }
    Base1(int i) {
        System.out.println("I am an overloaded Constructor with value of i as:."+i);
    }

    public int x;

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }
}
    class Derived1 extends Base1{
    Derived1(){
//        super(1);
        System.out.println("I am a Constructor of derived class.");
    }
    Derived1(int x,int y) {
        System.out.println("I am an overloaded Constructor of derived class with value of x as:."+x);
    }
        int y;
        public int getY() {
            return y;
        }
        public void setY(int y) {
            this.y = y;
        }
    }
    class childofDerived1 extends Derived1{
    childofDerived1(){
        System.out.println("I am a childofDerived Constructor.");
    }
    childofDerived1(int x,int y,int z) {
        super(x,y);
        System.out.println("I am an overloaded constructor of derived with value of z as:"+z);
    }

    }

public class constructorandinheritence {
    public static void main(String[] args) {
//        Base1 b=new Base1();
//        Derived1 d=new Derived1();
//Derived1 d1=new Derived1(1,2);
childofDerived1 c1=new childofDerived1(1,2,3);

    }
}
