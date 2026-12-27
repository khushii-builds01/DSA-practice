package Collection;

import java.util.ArrayDeque;

public class ArrayDequeBasics {
    public static void main(String[] args) {
        ArrayDeque<Integer> a = new ArrayDeque();
        a.offer(1);
        a.offerFirst(5);
        a.offerLast(6);
        System.out.println(a);

        a.pollFirst();
        a.pollLast();
        System.out.println(a);
        System.out.println(a.size());

        System.out.println(a.peek());
        System.out.println(a.peekFirst());
        System.out.println(a.peekLast());
    }
}
