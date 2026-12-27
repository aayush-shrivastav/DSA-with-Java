public class Patterns {
    public static void main(String[] args) {
        //solid Square Pattern
        //Pattern 1
//        int n = 4;
//        for(int row = 1; row <=n; row++){
//            //for each row-> n columns
//            for(int col = 1; col<=n;col++){
//                //print start
//                System.out.print("* ");
//            }
//            //for next line
//            System.out.println();
//        }

        //pattern 2
        //  Solid Rectangle Pattern
//        int n = 3;
//        for(int row = 1; row<=n; row++){
//            // for each row -> 5col
//            for(int col = 1; col<=5;col++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
        //pattern 3 ->  Right-Angle Triangle Pattern
//        int n = 5;
//        //outer row -> 5 rows
//        //it have variable col
//        for(int row = 1; row <=5 ; row++){
//            for(int col = 1;col<=row;col++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }


        //pattern 4
        // Rhombus Pattern
//        int  n = 5;
//        for(int row = 1; row <= n; row++){
//            // for each row -> space, stars
//
//            //spaces
//            for(int col=1;col<=n-row;col++){
//                System.out.print(" ");
//
//            }
//            //stars
//            for(int col= 1; col<=n; col++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }

        //inverted right angle triangle
//        int n = 5;
//        for(int row = 1; row <= n; row++){
//            //start
//            for(int col = 1; col<= n-row+1;col++){
//                System.out.print("* ");
//            }
//            System.out.println();
//            //space
//        }

        // Solid Pyramid Pattern
//        int n = 5;;
//        for(int row = 1; row <= n;row++){
//            for(int col = 1; col<=n-row;col++){
//                System.out.print(" ");
//            }
//            for(int col = 1; col <= 2*row-1; col++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }

        //Inverted Solid Pyramid Pattern
//          int n = 4;
//          for (int row = 1; row<= n; row++){
//              for(int col = 1; col <= row-1;col++){
//                  System.out.print(" ");
//              }
//              for(int col = 1; col <= 2*n-(2*row-1);col++){
//                  System.out.print("* ");
//              }
//              System.out.println();
//          }

        //Now Stated to Hollow Patterns
//        int n =4 ;
//        for(int row = 1; row <= n; row++){
//            for(int col = 1;col<=6; col++){
//                if(row == 1 || row ==n){
//                    System.out.print("* ");
//                }
//                else{
//                    if(col == 1 || col == 6){
//                        System.out.print("* ");
//                    } else {
//                        System.out.print(" ");
//                    }
//                }
//            }
//            System.out.println();
//        }


        //Hollow Right-Angle Triangle Pattern
//        int n = 8;
//
//        for (int row = 1; row <= n; row++) {
//            for (int col = 1; col <= row; col++) {
//                if (col == 1 || col == row || row == n) {
//                    System.out.print("* ");
//                } else {
//                    System.out.print("  ");
//                }
//            }
//            System.out.println();
//        }


        //Hollow Pyramid Pattern
//        int n = 5;
//        for(int row = 1; row <= n;row++){
//           //part1
//            for(int col = 1; col<=n-row;col++){
//                System.out.print("  ");
//            }
//          //part2
//            if(row == 1 || row == n){
//                for(int col = 1 ; col<= 2*row - 1; col++) {
//                    System.out.print("* ");
//                }
//            }
//            else{
//                System.out.print("* ");
//                for(int col = 1; col <= 2*row - 3;col++){
//                    System.out.print("  ");
//                }
//                System.out.print("* ");
//            }
//            System.out.println();
//
//        }

        //Solid Diamond Pattern
//        int n = 5;;
//        for(int row = 1; row <= n;row++){
//            //part1
//            //for space
//            for(int col=1; col<=n-row;col++){
//                System.out.print("  ");
//            }
//            for(int col =1; col<= 2*row-1;col++) {
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
//        for(int row = 1;row<=n;row++){
//            if (row == 1) {
//                continue;
//            }
//            for(int col =1;col<=row-1;col++){
//                System.out.print("  ");
//            }
//            for (int col = 1; col<= 2*n-(2*row-1);col++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }


        //Hollow Diamond Pattern

//        int n = 5;
//        for (int row = 1; row <= n; row++) {
//            //part1
//            for (int col = 1; col <= n - row; col++) {
//                System.out.print("  ");
//            }
//            if (row == 1) {
//                for (int col = 1; col <= 2 * row - 1; col++) {
//                    System.out.print("* ");
//                }
//            } else {
//                System.out.print("* ");
//                for (int col = 1; col <= 2 * row - 3; col++) {
//                    System.out.print("  ");
//                }
//                System.out.print("* ");
//            }
//            System.out.println();
//
//        }
//        for (int row = 1; row <= n; row++) {
//
//            if (row == 1) {
//                continue;
//            }
//            for (int col = 1; col <= row - 1; col++) {
//                System.out.print("  ");
//            }
//            if (row == n) {
//                System.out.print("* ");
//            } else {
//                System.out.print("* ");
//                for (int col = 1; col <= 2 * n - (2 * row + 1); col++) {
//                    System.out.print("  ");
//                }
//                System.out.print("* ");
//            }
//            System.out.println();
//
//        }

        //Butterfly Pattern

//        int n = 4;
//        //outer loop
//        for(int row = 1; row<=n;row++){
//            //part1
//            for(int col = 1; col<=row;col++){
//                System.out.print("* ");
//            }
//            //part2
//            for(int col=1;col<= 2*(n-row);col++){
//                System.out.print("  ");
//            }
//            //part3
//            for(int col = 1; col<=row;col++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
//        //interted
//        for(int row =1; row<=n;row++){
//            //part 4
//            for(int col= 1;col<=n-row+1;col++){
//                System.out.print("* ");
//            }
//            //part 5
//            for(int col = 1;col <= (2*row-n)+2;col++) {
//                System.out.print("  ");
//            }
//            //part 6
//            for(int col= 1;col<=n-row+1;col++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }


        //Number Triangle Pattern
//        int n =5;
//        //outerloop
//        for(int row = 1; row<=5;row++){
//            for(int col = 1; col <= row; col++){
//                System.out.print(col + " ");
//            }
//            System.out.println();
//        }

        //Floyd’s Triangle Pattern
        //1
        //2 3
        //4 5 6
        //7 8 9 10
        //11 12 13 14 15

        //--> sol
//        int n = 5;
//        int count = 1;
//        for(int row = 1; row <= n; row++){
//            for(int col =1;col<= row; col++){
//                 int ans = count;
//                System.out.print(ans+" ");
//                count++;
//            }
//
//            System.out.println();
//        }


        //Symmetric Number Pyramid Pattern
        //      1
        //    1 2 1
        //  1 2 3 2 1
        //1 2 3 4 3 2 1

//        int n = 4;
//        for(int row = 1; row<=n; row++){
//            //spaces
//            for(int col = 1; col <= n-row;col++){
//                System.out.print("  ");
//            }
//            //numbers
//            for (int col = 1 ; col<= row; col++){
//                System.out.print(col+ " ");
//            }
//            for(int col = 1; col< row; col++){
//
//                System.out.print(row - col  + " ");
//            }
//            System.out.println();
//        }

        //Number Pyramid Pattern
        //      1
        //    2 2 2
        //  3 3 3 3 3
        //4 4 4 4 4 4 4

//        int n = 4;
//        for(int row = 1; row<=n; row++){
//            //spaces
//            for(int col = 1; col <= n-row;col++){
//                System.out.print("  ");
//            }
//            //numbers
//            for (int col = 1 ; col<= 2*row- 1 ; col++) {
//                System.out.print(row+" ");
//            }
//            System.out.println();
//        }

        //Alphabet Triangle Pattern
        //A
        //A B
        //A B C
        //A B C D
        //A B C D E

//        int n = 5;
//        int alpha = 'A' - 1;
//        for(int row = 1; row<=n;row++){
//            for(int col = 1; col <= row;col++){
//                char ans = (char)(alpha + col);
//                System.out.print(ans+" ");
//
//            }
//            System.out.println();
//        }

        //Inverted Alphabet Triangle Pattern
        //A B C D E
        //A B C D
        //A B C
        //A B
        //A

//        int n = 5;
//        int alpha = 'A' - 1;
//        for(int row = 1; row<=n;row++){
//            for(int col = 1; col <= (n - row)+1;col++){
//                char ans = (char)(alpha + col);
//                System.out.print(ans+" ");
//            }
//            System.out.println();
//        }


        //Symmetric Alphabet Pyramid Pattern
        //      A
        //    A B A
        //  A B C B A
        //A B C D C B A

//        int n = 5;
//        int alpha = 'A' - 1;
//        for (int row = 1; row <= n; row++) {
//            for (int col = 1; col <= n - row; col++) {
//                System.out.print("  ");
//            }
//            for (int col = 1; col <= row; col++) {
//                char ans = (char) (alpha + col);
//                System.out.print(ans + " ");
//            }
//            for(int col = 1 ; col < row ; col++){
//                char ans = (char)(alpha + (row-col) );
//                System.out.print(ans+" ");
//            }
//            System.out.println();
//        }

        //Hourglass Shape Pattern
        //* * * * * * *
        //  * * * * *
        //    * * *
        //      *
        //    * * *
        //  * * * * *
        //* * * * * * *

//        int n = 4;
//        for(int row = 1; row <= n; row++){
//            for(int col = 1 ; col <= row -1; col++){
//                System.out.print("  ");
//            }
//            for(int col =1 ; col<= 2*n-(2*row-1);col++ ){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
//        for(int row = 1; row <= n; row++){
//            if(row == 1){
//                continue;
//            }
//            for(int col = 1 ; col <= n-row; col++){
//                System.out.print("  ");
//            }
//            for(int col =1 ; col<= 2*row -1;col++ ){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }

        //Zig-Zag Pattern
        //    *       *
        //  *   *   *   *
        //*       *       *

//        int n = 3;
////        part 1
//        for(int row = 1; row <= n; row++){
//            for(int col = 1; col <= n-row;col++){
//                System.out.print("  ");
//            }
//            if(row == 1){
//                System.out.print("* ");
//            }
//            else {
//                System.out.print("* ");
//                for(int col = 1; col <= 2* row -3; col++ ) {
//                    System.out.print("  ");
//                }
//                System.out.print("* ");
//            }
//            //part 2
//            for(int col = 1; col<= 2*(n-row)-1; col++){
//                System.out.print("  ");
//            }
//            // part 3
//            if (row == 1) {
//                System.out.print("* ");
//            } else {
//                if (row != n) {
//                    System.out.print("* ");
//                }
//
//                for (int col = 1; col <= 2 * row - 3; col++) {
//                    System.out.print("  ");
//                }
//
//                System.out.print("* ");
//            }
//
//            System.out.println();
//        }


    }
}
