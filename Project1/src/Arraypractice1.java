import java.util.Scanner;

public class Arraypractice1 {
    public static void main(String[] args) {

        //Practice problem 1
//        float sum=0;
//        float[]arr={54.20f,25.12f,65.12f,85.12f,15.15f};
//        for(float element:arr){
//            sum=sum+element;
//        }
//        System.out.println(sum);


        //Practice problem 2

//        Scanner scan = new Scanner(System.in);
//        System.out.println("Enter the value you wanna check:");
//        boolean isInArray = false;
//        float num;
//        num = scan.nextFloat();
//        float[]arr={54.20f,25.12f,65.12f,85.12f,15.15f};
//        for(float element:arr){
//            if(num==element){
//                isInArray=true;
//                break;
//            }
//        }
//        if(isInArray==true){
//            System.out.println("The value you wanna check is in the array");
//        }
//        else{
//            System.out.println("The value you wanna check is not in the array");
//        }


        //Practice problem 3
//
//        int[]marks={34,54,64,55,34};
//        int sum=0;
//        for(int element:marks){
//            sum=sum+element;
//        }
//        int avg=sum/marks.length;
//        System.out.println("The Average of physics marks is "+avg);

        //Practice problem 4

//        int [][]mat1={{1,2,3},
//                      {4,5,6}};
//        int [][]mat2={{1,2,3},
//                      {4,5,6}};
//        int [][]result={{0,0,0},
//                        {0,0,0}};
//        for(int i=0;i<mat1.length;i++){//row number of times
//            for(int j=0;j<mat1[i].length;j++){//column number of times
//                result[i][j]=mat1[i][j]+mat2[i][j];
//            }
//        }
//Printing the elements of a 2D Array
//for (int i=0;i<mat1.length;i++){//row number of times
//    for (int j=0;j<mat1[i].length;j++){//column number of times
//System.out.println(result[i][j] + " ");
//}
//    System.out.println("");
//}

        //Array Reversal Program using temp variable

            int[] arr={1324,23,354,40,55,6};
//            int l= arr.length;
//            int n=Math.floorDiv(l,2);
//        int temp;
//            for(int i=0;i<n;i++){
//                //Swap a[i] and a[l-i-1]
//                //a b temp
//                // |4|  |3|  |temp|
//                temp=arr[i];
//                arr[i]=arr[l-i-1];
//                arr[l-i-1]=temp;
//            }
//            for(int element:arr){
//                System.out.println(element);
//            }

        //Finding maximum element in an array

//        int max=Integer.MIN_VALUE;
//        for(int e:arr){
//            if(e>max){
//                max=e;
//            }
//        }
//        System.out.println("Maximum number is "+max);

        //Checking array is sorted or not
        boolean isSorted=true;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]>arr[i+1]){
                isSorted=false;
                break;
            }
        }
        if(isSorted){
            System.out.println("Sorted array");
        }
        else{
            System.out.println("Not sorted array");
        }



    }
}