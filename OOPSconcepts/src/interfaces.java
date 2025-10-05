interface Bicycle
{
    int a=45;
    int applyBrake(int decrement);
    void speedUp(int increment);
}
interface Bicycle2{
    public int a=55;
    void blowHorn();
    void blowWind();
}
class AvonCycle implements Bicycle
{
    void blowHorn(){
        System.out.println("PEE PEE POO POO.");
    }
    public int applyBrake(int decrement){
        System.out.println("Ruk JA sim sim");
        return decrement;
    }
    public void speedUp(int increment){
        System.out.println("Tej chal Sim Sim.");
    }
}
public class interfaces {
    public static void main(String[] args) {
        AvonCycle c=new AvonCycle();
        c.applyBrake(5);
        //You can create properties in interfaces
        //You cannot  modify the properties in Interfaces as they are final
        System.out.println(c.applyBrake(5));
    }
}
