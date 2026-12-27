package Methods;

public class PrintSum {
    static void printSum(int x, int y){
        System.out.print("SUM:"+ (x+y));
    }
    static int add(int a, int b){
        int SUM=a+b;
        return SUM;

    }
    static int add(int a, int b, int c){
        int ans=a+b+c;
        return ans;
    }
    static void main(){
        //printSum(10,5);

        //int result= add(10,30);
        //System.out.print("result:"+ result);

        int ans1=add(1,2);
        int ans2= add(1,2,3);
        System.out.println("ans1:"+ ans1);
        System.out.println("ans2:" + ans2);

    }

}
