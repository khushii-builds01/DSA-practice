package Collection;

import java.util.*;


public class CollectionDemo{
    public static void main(String[] args) {

        // List or Collection -> interface

        // ArrayList -> concrete class
        ArrayList<Integer> list = new ArrayList<>();

        // add
        list.add(10);
        list.add(20);
        list.add(30);
        System.out.println(list);
        list.add(40);
        System.out.println(list);

        // remove
        list.remove(0);
        System.out.println(list);

        // addAll
        List<Integer> list2= new ArrayList<>();
        list2.add(101);
        list2.add(102);
        list2.add(20);

        //addAll...list m add list2 elements
        list.addAll(list2);
        System.out.println(list);

        //removeAll...list m se remove all elements of list2
        list.removeAll(list2);
        System.out.println(list);

        //size of List
        System.out.println(list.size());

        // clear...for removing all elements
        System.out.println("Printing List2: "+list2);
        list2.clear();
        System.out.println(list2.size());

        // i want traverse a list using iterator
        Iterator<Integer> iterator = list.iterator();
        while(iterator.hasNext()){
            System.out.println("Element: " + iterator.next());
        }


         List<Integer> list3 = new ArrayList<>();
         list3.add(11);
         list3.add(12);
         list3.add(14);
         // get() used for getting particular element
         System.out.println(list3.get(2));

        // to change element inside link with changing index
         System.out.println("Before set:" +list3);
         list3.set(0,100);
         System.out.println("After set:" +list3);

         //toArray...can convert any collection into array
        Object[] arr= list3.toArray();
        for(Object obj:arr){
            System.out.println(obj);
        }

        //contains()...given element present(print true) or not(print false)
        System.out.println(list3.contains(100));

        // sort() an Arraylist
        list.add(12);
        list.add(6);
        System.out.println("PrintingEntire  list: " +list);
        Collections.sort(list);
        System.out.println(list);

        ArrayList<Integer> newList = (ArrayList<Integer>) list.clone();
        System.out.println("Printing Entire newList: "+newList);

        //ensureCapacity() sets minimum capacity of an array
        ArrayList<Integer> marks= new ArrayList<>();
        marks.ensureCapacity(100);

        // checks list is empty or not nd print true or false
        System.out.println(newList.isEmpty());

        //indexOf()...tells elements index
        System.out.println(newList.indexOf(40));


        // LinkedList is same as ArrayList just changed the name
        // addFirst and addlast
        System.out.println("printing Original List:" + list);
        //list.addFirst(101);

        LinkedList<Integer> ll = new LinkedList<>();
        // addFirst and addlast
        ll.add(10);
        System.out.println(ll);
        ll.addFirst(1);
        System.out.println(ll);
        ll.addLast(101);
        System.out.println(ll);

        System.out.println(ll.getFirst());
        System.out.println(ll.getLast());

        // give header value
        System.out.println(ll.peek());


        //poll....return or remove the element
        System.out.println("Before polling:"+ ll);
        System.out.println(ll.poll());
        System.out.println("After polling:"+ ll);


        // remove elements
        ll.removeFirst();
        System.out.println(ll);
        ll.removeLast();
        System.out.println(ll);

        //Stack methods implementations
        Stack<Integer> stack = new Stack<>();
        stack.push(2);
        stack.push(3);
        stack.push(4);
        System.out.println("Elements in stack:" + stack);

        stack.pop();
        System.out.println( stack);

        //it shows top element
        System.out.println(stack.peek());
        System.out.println(stack.search(2));
        System.out.println(stack.empty());

;


            }
        }


