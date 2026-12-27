package Collection;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;
import java.util.LinkedHashSet;

public class HashSetBaiscs {
    public static void main(String[] args) {
        Set<Integer> st = new LinkedHashSet<>();
        // duplication not allowed + order doesn't preserveRelation R has 6 tuples and S has 4 tuples, and they are union-compatible with 2 tuples common. How many tuples are in R ∪ S?

        st.add(1);
        st.add(1);
        st.add(2);
        st.add(2);
        st.add(2);
        st.add(2);
        st.add(3);
        st.add(3);
        st.add(3);
        System.out.println(st);

//        Set<Integer> set1 = new HashSet<>();
//        Set<Integer> set2 = new HashSet<>();
//        set1.add(10);
//        set1.add(20);
//        set1.add(30);
//        set1.add(40);
//
//        set2.add(30);
//        set2.add(40);
//        set2.add(50);
//        set2.add(60);
//
//        System.out.println(set1);
//        set1.retainAll(set2);
//        System.out.println(set1);
//        System.out.println(set2);
//
//        System.out.println(set1.containsAll(set2));
//        System.out.println(set2.containsAll(set1));
//
    }
}
