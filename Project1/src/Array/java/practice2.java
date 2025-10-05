package Array.java;

import java.util.Scanner;

public class practice2

{

    //Problem 1:Multiplication Table


//    static void table(int n){
//       for(int i=1;i<=10;i++){
//            System.out.format("%d x %d = %d\n",n,i,n*i);
////        }
//
//    }
//    public static void main (String args[])
//    {
////        Scanner sc=new Scanner(System.in);
////        System.out.println("Enter the number whose table you want:");
////        int n=sc.nextInt();
////        table(n);
//    }


    //Problem 2:Stars pattern printing

//static void pattern1(int n){
//    for(int i=0;i<n;i++){
//        for(int j=0;j<i+1;j++){
//            System.out.print("*");
//        }
//        System.out.println("");
//    }
//
//}
//    public static void  main(String args[]){
//        Scanner sc=new Scanner(System.in);
//        System.out.println("Enter the number of rows for how much you want stars:");
//        int n=sc.nextInt();
//        pattern1(n);
//    }


    //Problem 3:Sum of first n natural numbers
// static int sumRec(int n){
//     //sum(n)=1+2+3+4+n
//     //sum(n)=1+2+3+..+n-1+n
//     //sum(n)=sum(n-1)+n
//
//     if(n==1){
//         return 1;
//     }
//     else{
//         return n+sumRec(n-1);
//     }


    //Pattern 2

//    static void pattern2(int n){
//        for(int i=n;i>=0;i--){
//            for(int j=i;j>=0;j--){
//                System.out.print("*");
//            }
//            System.out.println();
//        }

    //Fibonacci Series

//    static int fib(int n) {
//
//        if (n == 1 || n == 2) {
//            return n - 1;
//        }
//            else
//            {
//                return fib(n - 1) + fib(n - 2);
//            }
//        }


//Star printing using recursion

static void pattern_rec(int n){
    if(n>0){
    pattern_rec(n-1);
        for(int i=0;i<n;i++){
            System.out.println("*");
        }
        System.out.println();
    }
}

        public static void main (String args[]){
//        System.out.println("Enter the value for n:");
//        Scanner sc=new Scanner(System.in);
//        int n=sc.nextInt();
//        sumRec(n);
//        System.out.println("Sum of n is: " + sumRec(n));
//        Scanner sc=new Scanner(System.in);
//        int n=sc.nextInt();
//        pattern2(n);
            System.out.println("Enter the value of n:");
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
//            System.out.println(fib(n));
            pattern_rec(n);
        }
    }
