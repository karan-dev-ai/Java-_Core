package Array;

public class methodoverloading {
    static void foo() {
        System.out.println("Good Morning Bro.");
    }

    static void foo1(int a) {//yaha pe ye wala a parameter hai {
        System.out.println("Good Morning " + a + " Bro.");
    }


    //static void change(int a){

    //a=9999;
//}
//static void change2(int []arr){
//    arr[0]=999;
//}
//    static void tellJoke(){
//        System.out.println("Fucked Upp");
//    }
    public static void main(String[] args) {
//        tellJoke();
//        int[] marks = {23, 43, 543, 34, 34, 33};

        //Changing the integer
//int x=45;
//change(x);
//        System.out.println("The value of x is "+x);

        //Changing the array
//        change2(marks);
//        System.out.println(marks[0]);
        foo();
        foo1(1);
        //Arguements are actual values

//Method
    }
}