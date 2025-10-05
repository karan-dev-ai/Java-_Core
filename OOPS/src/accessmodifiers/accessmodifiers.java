package accessmodifiers;
class myEmployee{
    private int id;
    private String name;

    public String getName(){
        return name;
    }
    public void setName(String n){
        name=n;
    }
    public int getId(){
        return id;
    }
    public void setId(int i){
        id=i;
    }

}
public class accessmodifiers {
    public static void main(String[] args) {
myEmployee zhandu=new myEmployee();
//zhandu.id=200;
//zhandu.name="John Don";  //Throws an error due to private access modifier
        zhandu.setName("Zhandu");
        System.out.println(zhandu.getName());
        zhandu.setId(100);
        System.out.println(zhandu.getId());
    }
}
