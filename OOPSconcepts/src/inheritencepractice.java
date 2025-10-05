class Circle{
    public int radius;
    Circle(){
        System.out.println("I am non-param of circle");
    }
    Circle(int radius){
        System.out.println("I am a Circle parameterised constructor.");
        this.radius=radius;
    }
    public double area(float r){
        return r*r*Math.PI;
    }
}
class Cyclinder extends Circle{
    Cyclinder(int radius,int height){
        System.out.println("I am a Cyclinder parameterised constructor.");
        this.height=height;
    }
    public int height;
    public double area(float radius,float height){
        return radius*radius*Math.PI*height;
    }
}
public class inheritencepractice {
    public static void main(String[] args) {
        Circle c=new Circle(12);
        Cyclinder cy=new Cyclinder(12,3);

    }
}
