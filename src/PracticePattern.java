public class PracticePattern {
    public static void main(String[] args) {
        //Q-1
//        int n=4;
//        for(int row=1; row<=n; row++) {
//            for (int col = 1; col <= n; col++) {
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
        //Q-2
//        int n=5;
//        for(int row=1;row<=n;row++){
//            for(int col=1;col<=row;col++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }

        //Q-3
//        int n=5;
//        for(int row=1;row<=n;row++){
//            //spaces
//            for(int col=1;col<=n-row;col++){ // col vary krra isliye formula n-row warna 4 le lete
//                System.out.print(" ");
//            }
//            // stars
//            for(int col=1;col<=5;col++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }

        //Q-4
//        int n=5;
//        for(int row=1; row<=n; row++){
//            // stars
//            for(int col=1; col<=n-row+1; col++){
//                System.out.print("* ");
//            }
//
//            System.out.println();
//        }
        //Q-5
//        int n=5;
//        for(int row=1;row<=n;row++){
//            //spaces
//            for(int col=1;col<=n-row;col++){
//                System.out.print("  ");
//            }
//            // stars
//            for(int col=1;col<=2*(row)-1;col++){
//                System.out.print("* ");
//            }
//            System.out.println();
//
//        }

        //Q-6
//        int n=4;
//        for(int row=1;row<=n;row++){
//            //spaces
//            for(int col=1;col<=row-1;col++){
//                System.out.print("  ");
//            }
//            //stars
//            for(int col=1;col<=2*(n-row)+1;col++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
        //Q-7
//        int n=4;
//        for(int row=1;row<=n;row++){
//            for(int col=1;col<=6;col++){
//                if( row==1 || row==n){
//                    System.out.print("* ");
//                }
//                else{
//                    if(col==1){
//                        System.out.print("* ");
//                    }
//                    else if(col==6){
//                        System.out.print("* ");
//                    }
//                    else {
//                        System.out.print("  ");
//
//                    }
//                }
//            }
//            // move to next row
//            System.out.println();
//        }
        //Q-8
//        int n=10;
//        for(int row=1;row<=n;row++){
//            if(row==1|| row==2 || row==n){
//                for(int col=1;col<=row;col++){
//                    System.out.print("* ");
//                }
//            }
//            else{
//                // 1 star
//                System.out.print("* ");
//
//                //spaces(row-2)
//                for(int col=1;col<=row-2;col++){
//                    System.out.print("  ");
//                }
//                //1 star
//                System.out.print("* ");
//
//            }
//            System.out.println();
//        }
        //Q-9
//        int n=5;
//        for(int row=1;row<=n;row++){
//            //spaces
//            for(int col=1;col<=n-row;col++){
//                System.out.print("  ");
//            }
//            if(row==1 || row==n){
//                for(int col=1;col<=2*row-1;col++){
//                    System.out.print("* ");
//                }
//
//            }
//            else{
//                // 1 star
//                System.out.print("* ");
//
//                //spaces(2*row-3)
//                for(int col=1;col<=2*row-3;col++){
//                    System.out.print("  ");
//                }
//                //1 star
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
        //Q-10
//        int n=5;
//        for(int row=1;row<=n;row++){
//            for(int col=1;col<=n-row;col++){
//                System.out.print("  ");
//            }
//            for(int col=1;col<=2*row-1;col++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
//        for(int row=1;row<=n;row++){
//            if(row==1){
//                continue;
//            }
//            for(int col=1;col<=row-1;col++){
//                System.out.print("  ");
//            }
//            for(int col=1;col<=2*(n-row)+1;col++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }

        //Q-11
        //part-1
//        int n = 5;
//        for(int row=1;row<=n;row++) {
//            //spaces
//            for (int col = 1; col <= n - row; col++) {
//                System.out.print("  ");
//            }
//            if (row == 1 ) {
//                for (int col = 1; col <= 2 * row - 1; col++) {
//                    System.out.print("* ");
//                }
//
//            } else {
//                // 1 star
//                System.out.print("* ");
//
//                //spaces(2 * row - 3)
//                for (int col = 1; col <= 2 * row - 3; col++) {
//                    System.out.print("  ");
//                }
//                //1 star
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
//        //part-2
//        for(int row=1;row<=n-1;row++) {
//            //part-1
//            for(int col = 1; col <=row; col++) {
//                System.out.print("  ");
//            }
//            //part-2
//            if (row ==(n-1)) {
//                System.out.print("* ");
//            }
//            else{
//                // remaining rowa
//                //1 star
//                System.out.print("* ");
//
//                // 2*(n-r)-3 spaces
//                for (int col = 1; col <=2*(n-row)-3; col++) {
//                    System.out.print("  ");
//                }
//                //1 star
//                System.out.print("* ");
//            }
//            //move to next row
//            System.out.println();
//        }
        //Q-12
//        int n=4;
//        for(int row=1;row<=n;row++){
//            //part-1
//            for(int col=1;col<=row;col++){
//                System.out.print("* ");
//            }
//            //part-2
//            for(int col=1;col<=2*(n-row);col++){
//                System.out.print("  ");
//            }
//            //part-3
//            for(int col=1;col<=row;col++){
//                System.out.print("* ");
//
//            }
//            System.out.println();
//        }
//        // inverted symmetrical half
//        for(int row=1;row<=n;row++){
//            //part-4
//            for(int col=1;col<=2*n-row-3;col++){
//                System.out.print("* ");
//            }
//            //part-5
//            for(int col=1;col<=2*row-2;col++){
//                System.out.print("  ");
//            }
//            //part-6
//            for(int col=1;col<=2*n-row-3;col++){
//                System.out.print("* ");
//            }
//
//            System.out.println();
//        }
        //Q-13
//        int n=5;
//        for (int row=1;row<=n;row++){
//            for (int col=1;col<=row;col++){
//                System.out.print(col +" ");
//            }
//            System.out.println();
//        }
        //Q-14
//         int n=5;
//         int count=1;
//          for (int row=1;row<=n;row++){
//            for (int col=1;col<=row;col++){
//                System.out.print(count+ " ");
//                count++;
//              }
//              System.out.println();
//          }
        //Q-15
//        int n=5;
//        for(int row=1;row<=n;row++){
//            for(int col=1;col<=row;col++){
//                int a=col;
//                int b=('A'-1);
//                int ans= a+b;
//                char finalAns= (char)ans;
//                System.out.print(finalAns+" ");
//            }
//            System.out.println();
//        }
        //Q-16
//        int n=5;
//        for(int row=1;row<=n;row++){
//            for(int col=1;col<=row;col++){
//                int a =n-col;
//                int b='A';
//                int ans= a+b;
//                char finalAns= (char)ans;
//                System.out.print(finalAns +" ");
//            }
//            System.out.println();
//        }
        //Q-17
//        int n=4;
//        for(int row=1;row<=n;row++){
//            //part-1
//            for(int col=1;col<=n-row;col++){
//                System.out.print("  ");
//            }
//            //part-2
//            for(int col=1;col<=row;col++){
//                System.out.print(col+ " ");
//            }
//            //part-3
//            int rowValue= row;
//            int decRowValue= row-1;
//            for(int col=1;col<=row-1;col++){
//                System.out.print(decRowValue+ " ");
//                        decRowValue--;
//            }
//            System.out.println();
//        }
        //Q-18
//        int n=4;
//        for(int row=1;row<=n;row++){
//            //part-1
//            for(int col=1;col<=n-row;col++){
//                System.out.print("  ");
//            }
//            //part-2
//            for(int col=1;col<=row;col++){
//                System.out.print(row+" ");
//            }
//            //part-3
//            for(int col=1;col<=row-1;col++){
//                System.out.print(row+" ");
//            }
//            System.out.println();
//        }
        //Q-19
        int n=4;
        for(int row=1;row<=n;row++){
            //part-1
            for(int col=1;col<=n-row;col++){
                System.out.print("  ");
            }
            //part-2
            for(int col=1;col<=row;col++){
                int a= col;
                int b= 'A'-1;
                int ans= a+b;
                char finalAns= (char)ans;
                System.out.print(finalAns+" ");
            }
            //part-3
            char toPrint= (char)(row+ 'A'-2);
            for(int col=1;col<=row-1;col++){
                System.out.print(toPrint+" ");
                toPrint--;
            }
            System.out.println();
        }

     }
   }
