package oops;
class Monkey{
    void jump(){
        System.out.println("jump");
    }
    void bite(){
        System.out.println("bite");
    }}
    interface BasicAnimal{
        void eat();
        void sleep();
    }
    class Human extends Monkey implements BasicAnimal {
        void speak() {
            System.out.println("speak");
        }
           public void eat(){
                System.out.println("eat");
            }
            public void sleep(){
                System.out.println("sleep");
            }
        }
public class pracque2 {
    public static void main(String[] args) {
Human h = new Human();
h.speak();
h.eat();
h.sleep();
h.bite();

Monkey m = new Human();
//m.speak();-->cannot use speak method because the reference is monkey which does not
        //have speak method
        BasicAnimal a = new Human();
        //a.speak(); ye kaam nhi karega

    }
}
