package Array.java;

import java.util.Scanner;

//public class Recurssion {
////    static int factorial(int n){
////        if(n==1||n==0){
////            return 1;
////        }
////        else {
////            return n*factorial(n-1);
////        }
//
//
//    static int fibonacci(int n){
//        int sum=0;
//        for (int i=0;i<=n;i++){
//            return sum=sum+i;
//        }
//
//    }
//    public static void main(String[] args) {
//        int fibonacci=fibonacci(5);
//        System.out.println(fibonacci);
//    }
//int n;
//        System.out.println("Enterr the factorial to be of n:");
//        Scanner sc = new Scanner(System.in);
//        n = sc.nextInt();
//        factorial(n);
//        System.out.println("The factorial of "+n+" is "+factorial(n));
//    }
//}
public class Recurssion {

    // Recursive function to calculate Fibonacci number at position n
    static int fibonacci(int n) {
        if (n <= 1) {
            return n; //  fib 0=0, fib 1 =1
        } else {
            return fibonacci(n - 1) + fibonacci(n - 2);
        }
    }

    public static void main(String[] args) {
        int n ;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the value of n :");
        n = sc.nextInt();

        System.out.println("Fibonacci at position " + n + " is: " + fibonacci(n));
    }
}
