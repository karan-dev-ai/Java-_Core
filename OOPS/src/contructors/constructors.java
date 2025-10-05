package contructors;
class myEmployee{
    private int id;
    private String name;

//    public myEmployee() {
//        id=33;
//        name="zhandu";
//    }

    public myEmployee(int id, String name){
        this.id = id;
        this.name = name;
    }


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
public class constructors {
    public static void main(String[] args) {
myEmployee zhandu=new myEmployee(33,"Karan");
//zhandu.setName("zhandu");
//zhandu.setId(11);
        System.out.println(zhandu.getName());
        System.out.println(zhandu.getId());
    }
}
