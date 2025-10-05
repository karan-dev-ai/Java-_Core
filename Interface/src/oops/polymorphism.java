package oops;

interface myCamera2 {
    void takePicture();
    void recordVideo();
    private void greet() {
        System.out.println("Hello World");
    }
    default void record4KVideo() {
        System.out.println("Hello World");
    }
}
class MyCellPhone3 {
    void callNumber() {
        System.out.println("Call Number");
    }
    void pickCall() {
        System.out.println("Pick Call");
    }
}
interface myWifi2 {
    String[] getNetworks();
    void connectToNetwork(String network);
}
class mySmartPhone2 extends MyCellPhone3 implements myCamera2, myWifi2 {
    public void takePicture() {
        System.out.println("Take Picture");
    }
    public void recordVideo() {
        System.out.println("Record Video");
    }
    public void connectToNetwork() {
        System.out.println("Connect to Network: ");
    }
    public void sampleMethod() {
        System.out.println("Sample Method");
    }

    public String[] getNetworks() {
        return new String[]{"abc", "def"};
    }

    @Override
    public void connectToNetwork(String network) {

    }
}
public class polymorphism {
    public static void main(String[] args) {
        myCamera2 cam = new mySmartPhone2(); // this is a smartphone ,but we are using it as a camera
        cam.takePicture();
        cam.record4KVideo();
        //cam.getNetworks(); //Not allowed
        //cam.sampleMethod();//yeh bhi not allowed hai
        mySmartPhone2 sm = new mySmartPhone2();
        sm.takePicture();
        sm.recordVideo();
//        sm.callNumber();
    }
}
