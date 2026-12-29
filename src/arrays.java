import java.util.Scanner;

public class arrays {
    static void main(String[] args) {

//        //Decalarion
//        int arr [];
//        //allocation
//        arr = new int[5];
//        //init
//        int brr[] = {100,2,3,4};

        // for accesssing array values
//        System.out.println("first position:"+brr[0]);

//        int n = brr.length;
//        for(int index = 0; index<= n-1; index++){
//            System.out.println("index value is :"+ index);
//            System.out.println("array value-> :" + brr[index]);
//        }


        // also accesing value using for each loop
//        for(int val: brr){//: each value of brr
//            System.out.println(val);
//        }


        //Take a input in array from users

//        int arr[] = new int[5];
//        Scanner sc = new Scanner(System.in);
//        int n = arr.length;
//        //input
//        for (int i = 0; i < n; i++) {
//            System.out.println("Provide input for index :"+ i);
//            arr[i] = sc.nextInt();
//        }
//        //print
//        System.out.println("Your array Contain");
//        for(int val:arr){
//            System.out.println(val);
//        }

        // practice


        //sum the array value
//        int arr[] = {10,20,40,10,20,12};
//        int n = arr.length;
//        int sum = 0;
//        for (int i = 0; i < n; i++) {
//            int value = arr[i];
//            sum =  sum + value;
//        }
//        System.out.println(sum);
//        int arr[] = {10,20,40,10,20,12};
//        int n = arr.length;
//        int mul = 1;
//        for (int i = 0; i < n; i++) {
//            int val = arr[i];
//            mul = mul * val;
//        }
//        System.out.println(mul);


        //find maximum and minimum value in list of array
        //
        //
        //
//        int arr[] = {3, 2, -5, 21, 10};
//        int n = arr.length;
//        int max = arr[0];
//        int min = arr[0];
//        // for maximum
//        for (int i = 0; i < n; i++) {
//            if(max < arr[i]){
//                max = arr[i];
//            }
//        }
//        for (int i = 0; i < n; i++) {
//            if (min > arr[i]) {
//                min = arr[i];
//            }
//        }
//        System.out.println("maximum value : " + max);
//        System.out.println("minimum value : " + min);


        //2d array

        //decalaration
//        int[][] arr;
//
//        //allocation
//        arr = new int[3][4];
        //init
//        int[][]brr = {
//                {1,2},
//                {2,3},
//                {3,4},
//                {4,5}
//        };
//     System.out.println(brr[3][0]);
//
//        int rowLength = brr.length;
//        int colLength = brr[0].length;
//
//        for(int i = 0; i< rowLength; i++){
//            for (int j = 0; j<colLength;j++){
//                System.out.print(brr[i][j] + " ");
//            }
//            System.out.println();
//        }


        //jaged array print row and col
//        int[][]brr = {
//                {1,2},
//                {2,3,4,},
//                {3,4,3,4},
//                {4,5}
//        };
//        int rowLength = brr.length;
//        for(int i = 0; i< rowLength; i++){
//            int colLength = brr[i].length;
//            for (int j = 0; j<colLength;j++){
//                System.out.print(brr[i][j] + " ");
//            }
//            System.out.println();
//        }

        //traversal 2d array

//        int[][] brr = {
//                {1, 2},
//                {2, 3, 4,},
//                {3, 4, 3, 4},
//                {4, 5}
//        };
//
//        for (int rowIndex = 0; rowIndex <= brr.length - 1; rowIndex++) {
//            for (int colIndex = 0; colIndex <= brr[rowIndex].length; colIndex++) {
//                System.out.println(brr[rowIndex][colIndex] + " ");
//            }
//            System.out.println();
//        }

        // ----------------input in 2d array----------------

//        int arr[][] = new int[3][3];
//        Scanner sc = new Scanner(System.in);
//        for (int i = 0; i < arr.length; i++) {
//            for (int j = 0; j < arr[i].length; j++) {
//                System.out.println("provide value for row"+i+"provide value for col"+ j);
//                arr[i][j] = sc.nextInt();
//            }
//        }

        // printing
//        for (int rowIndex = 0; rowIndex <= arr.length - 1; rowIndex++) {
//            for (int colIndex = 0; colIndex < arr[rowIndex].length; colIndex++) {
//                System.out.print(arr[rowIndex][colIndex] + " ");
//            }
//            System.out.println();
//        }



        //hw -> aaisa tarika find karo har
        // ek row ke alag memory allocate karu
        // alag alag col ki memory (row 1 -  mai 2 col ki memory, row 2 par 4
        // col ki memory allocate ho so on


    }
}
