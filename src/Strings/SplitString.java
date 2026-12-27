package Strings;

public class SplitString {
    static void main() {
        String input="my,name,is,khushi";
        // we want input as string in arr
        String[] words=input.split(",");
        for(int i=0;i<words.length;i++) {
            System.out.println(words[i]);
        }

    }
}
