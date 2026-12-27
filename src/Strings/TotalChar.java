package Strings;

public class TotalChar {
    static void main() {
        String name="Kishu";
        char[] arr=name.toCharArray();
        int count=0;
        for(int i=0;i<arr.length;i++) {
            count++;
        }
        System.out.print(count);

    }
}
