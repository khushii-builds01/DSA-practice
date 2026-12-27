import java.sql.SQLOutput;

public class patterns {
    static void main() {
        //Q--1
//        int n=3;
//        for(int row=1; row<=n; row++){
//            for(int col=1; col<=5; col++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }

//        //Q--2
//        int n=5;
//        for(int row=1; row<=n; row++){
//            for(int col=1; col<=row; col++){
//                System.out.print("* ");
//
//            }
//            System.out.println();
//
//        }
        //Q--3
//        int n = 5;
//        for (int row = 1; row <= n; row++) {
//            for (int col = 1; col <= n - row; col++) {
//                System.out.print(" ");
//            }
//            for (int col = 1; col <= n; col++) {
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
        //Q--4
//        int n = 5;
//        for (int row = 1; row <= n; row++) {
//            for (int col = 1; col <= n-row+1; col++) {
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
        // Q--5
//        int n = 5;
//        for (int row = 1; row <= n; row++) {
//            for (int col = 1; col <= n - row; col++) {
//                System.out.print(" ");
//            }
//            for (int col = 1; col <= 2 * row - 1; col++) {
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
        // Q--6
//        int n=5;
//        for(int row=1; row<=n; row++) {
//            //for each row-> variable columns
//            //spaces
//            for (int col = 1; col <= row - 1; col++) {
//                System.out.print(" ");
//            }
//            //stars
//            for (int col = 1; col <= 2 * n - 2 * row - 1; col++) {
//                System.out.print("* ");
//            }
//
//            // move to next line
//            System.out.println();
//        }
        //Q--7
//        int n = 4;
//        for (int row = 1; row <= n; row++) {
//            //for each row--6 col
//            for (int col = 1; col <= 6; col++) {
//                if (row == 1 || row == n) {
//                    System.out.print("* ");
//                } else {
//                    //for middle rows
//                    if (col == 1 || col == 6) {
//                        System.out.print("* ");
//                    } else {
//                        System.out.print("  ");
//                    }
//                }
//
//            }
//            System.out.println();
//        }

        //Q--8
//        int n=10;
//        if(row==1 || row==2|| row==n){
//            for(int col=1; col<=row; col++){
//                System.out.print("* ");
//            }
//        }
//        else{
//            // middle rows
//            // print 1*
//            System.out.print("* ");
//            // row-2 spaces
//            for(int col=1; col<=row-2; col++){
//                System.out.print("  ");
//            }
//            // print 1*
//            System.out.print("* ");
//        }
//        System.out.println();
//    }        for(int row=1; row<=n; row++){
            // each row--variable col


    //Q--9
        int n=5;
        for (int row= 1; row<= n; row++) {
            //part-1
            for (int col= 1; col<= n-row; col++) {
                System.out.print("  ");
            }
            //part-2
                if(row==1 ||row==n){
                    for(int col=1; col<=2*row-1; col++){
                        System.out.print("* ");
                    }
                }
                else{
                    // middle row
                    // print1*
                    System.out.print("* ");
                    //spaces
                    for(int col=1; col<=2*row-3; col++) {
                        System.out.print("  ");
                    }
                    // print 1*
                    System.out.print("* ");

                }
                //move to next row
            System.out.println();
            }
         }
      }








