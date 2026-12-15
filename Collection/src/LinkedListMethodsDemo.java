import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

//Maintains insertion order.
//Allows duplicate elements.
//Allows null values.
//Supports index-based operations.
//Supports insertion and removal at both ends.
//Can be used as a List, Queue, or Deque.
//Is not synchronized by default.

public class LinkedListMethodsDemo {
    public static void main(String[] args){
    // LinkedList implements List and Deque; it maintains insertion order and allows duplicates.
    LinkedList<Integer> numbers = new LinkedList<>();
    numbers.add(20); // Inherited List/Collection method: append.
    System.out.println("Initial list: " + numbers);//[20]

    // 1. addFirst(E): Insert at the head.
    numbers.addFirst(10);
    System.out.println("1. addFirst(10): " + numbers);//[10, 20]

    // 2. addLast(E): Insert at the tail.
    numbers.addLast(30);
    System.out.println("2. addLast(30): " + numbers);//[10, 20, 30]

    // 3. getFirst(): Read head; throws NoSuchElementException when empty.
    System.out.println("3. getFirst(): " + numbers.getFirst());//10

    // 4. getLast(): Read tail; throws NoSuchElementException when empty.
    System.out.println("4. getLast(): " + numbers.getLast());//30

    // 5. removeFirst(): Remove and return head; throws when empty.
    System.out.println("5. removeFirst(): " + numbers.removeFirst() + "; list = " + numbers);//10; list = [20, 30]

    // 6. removeLast(): Remove and return tail; throws when empty.
    System.out.println("6. removeLast(): " + numbers.removeLast() + "; list = " + numbers);//30; list = [20]

    // 7. offerFirst(E): Insert at head; returns true if successful.
    System.out.println("7. offerFirst(5): " + numbers.offerFirst(5) + "; list = " + numbers);//true; list = [5, 20]

    // 8. offerLast(E): Insert at tail; returns true if successful.
    System.out.println("8. offerLast(30): " + numbers.offerLast(30) + "; list = " + numbers);//true; list = [5, 20, 30]

    // 9. peekFirst(): Read head, or null when empty.
    System.out.println("9. peekFirst(): " + numbers.peekFirst());//5

    // 10. peekLast(): Read tail, or null when empty.
    System.out.println("10. peekLast(): " + numbers.peekLast());//30

    // 11. pollFirst(): Remove and return head, or null when empty.
    System.out.println("11. pollFirst(): " + numbers.pollFirst() + "; list = " + numbers);//5; list = [20, 30]

    // 12. pollLast(): Remove and return tail, or null when empty.
    System.out.println("12. pollLast(): " + numbers.pollLast() + "; list = " + numbers);//30; list = [20]

    // 13. descendingIterator(): Iterate from tail to head.
    Collections.addAll(numbers, 40, 50, 60);
    Iterator<Integer> reverseIterator = numbers.descendingIterator();
    System.out.print("13. descendingIterator(): ");
    while (reverseIterator.hasNext()) {
        System.out.print(reverseIterator.next() + " ");// 60 50 40 20
    }
    System.out.println();

    // Empty-list behavior: peek/poll return null, get/remove throw exceptions.
    LinkedList<Integer> empty = new LinkedList<>();
        System.out.println("Empty peekFirst(): " + empty.peekFirst());//null
        System.out.println("Empty pollLast(): " + empty.pollLast());//null
        try {
        empty.getFirst();
    } catch (java.util.NoSuchElementException exception) {
        System.out.println("Empty getFirst(): NoSuchElementException");//NoSuchElementException
    }

    // List reference supports List methods, but not Deque-specific methods.
    List<Integer> asList = new LinkedList<>();
        asList.add(100);
        System.out.println("List reference: " + asList);//[100]
    }
}
