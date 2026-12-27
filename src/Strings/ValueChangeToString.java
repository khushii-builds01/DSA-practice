package Strings;

public class ValueChangeToString {
    static void main() {
        int num=123;
        String str=String.valueOf(num);
        //when +1 operates in int value adds
        System.out.println(num+1);

        // when+1 operates in string value concatenate
        System.out.println(str+1);

    }
}
