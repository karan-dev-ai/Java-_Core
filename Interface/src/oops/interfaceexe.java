package oops;
interface Camera{
    void takeSnap();
    void recordVideo();
    private void greet(){
        System.out.println("Hello World");
    }//ye class toh use nhi krr sakta prr niche default mai isko daal ke use krr sakte hai
    default void record4k(){
        greet();
        System.out.println("Recording Video in 4K");
    }
}
interface Wifi{
    String[] getNetworks();
    void connectToNetwork(String network);
}
class CellPhone{
    void callNumber(int number){
        System.out.println("Calling "+number);
    }
    void pickCall(){
        System.out.println("Picking call");
    }
}
class SmartPhone extends CellPhone implements Wifi,Camera{
    public  void takeSnap() {
        System.out.println("Taking snap");
    }
    public void recordVideo() {
        System.out.println("Recording video");
    }
    public void connectToNetwork(String network) {
        System.out.println("Connecting to "+network);
    }
    @Override
    public String[] getNetworks() {
        String []networkList={"abc","def"};
        return networkList;
    } }
public class interfaceexe {
    public static void main(String[] args)
    {
        SmartPhone s=new SmartPhone();
        s.record4k();
        s.takeSnap();
        s.recordVideo();
        //s.greet(); this throws an error as it is declared as private
        String[] ar=s.getNetworks();
        for(String item:ar){
            System.out.println(item);
        }
    }
}