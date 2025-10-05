class Ekclass{
    int a;
    public int getA() {
        return a;
    }
    Ekclass(int v){
        a=v;

    }
    public int returnone(){
        return 1;
    }
}
class DoClass extends Ekclass{
    DoClass(int c){
        super(c);
        System.out.println("Mai ek constructor hoon.");
    }
}
public class thisandsuper {
    public static void main(String[] args) {
        Ekclass e=new Ekclass(5);
        System.out.println(e.getA());
        DoClass d=new DoClass(5);
    }
}
