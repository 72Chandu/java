//Maintains insertion order: Elements retain their positions.
//Allows duplicates: The same element can appear multiple times.
//Supports index-based access: Elements can be accessed using indexes starting from 0.
//Allows null values: Common implementations such as ArrayList and LinkedList permit nulls.

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class ListMethodsDemo {
    public static void main(String[] args){
        List<Integer> numbers=new ArrayList<>();

        // 1. add(value): Append one element.
        numbers.add(10);
        numbers.add(20);
        numbers.add(20); // Lists allow duplicates.
        System.out.println("1. add(value): " + numbers);// [10, 20, 20]

        // 2. add(index, value): Insert and shift later elements right.
        numbers.add(1,15);
        System.out.println("2. add(index, value): " + numbers);//[10, 15, 20, 20]

        // 3. addAll(collection): Append another collection.
        numbers.addAll(List.of(30, 40));
        System.out.println("3. addAll(collection): " + numbers);//[10, 15, 20, 20, 30, 40]

        // 4. addAll(index, collection): Insert multiple elements at an index.
        numbers.addAll(2,List.of(16, 17));
        System.out.println("4. addAll(index, collection): " + numbers);//[10, 15, 16, 17, 20, 20, 30, 40]

        // 5. get(index): Read an element without changing the list.
        System.out.println("5. get(0): " + numbers.get(0));//10

        // 6. set(index, value): Replace the element at an index.
        Integer previous=numbers.set(0,100);
        System.out.println("6. set(0, 100): " + numbers + "; replaced " + previous);//[100, 15, 16, 17, 20, 20, 30, 40]; replaced 10


        // 7. remove(index): Remove by position (returns removed value).
        Integer removedAtIndex = numbers.remove(1);
        System.out.println("7. remove(1): " + numbers + "; removed " + removedAtIndex);// remove(1): [100, 16, 17, 20, 20, 30, 40]; removed 15

        // 8. remove(object): Remove first occurrence of a matching value.
        boolean removedValue = numbers.remove(Integer.valueOf(20));
        System.out.println("8. remove(Integer.valueOf(20)): " + numbers + "; success " + removedValue);//[100, 16, 17, 20, 30, 40]; success true

        // 9. indexOf(value): First matching index, or -1.
        System.out.println("9. indexOf(20): " + numbers.indexOf(20));//3

        // 10. lastIndexOf(value): Last matching index, or -1.
        numbers.add(20);
        System.out.println("10. lastIndexOf(20): " + numbers.lastIndexOf(20));//6

        // 11. subList(from, to): Backed view, from inclusive, to exclusive.
        List<Integer> view = numbers.subList(1, 3);//3 excluded
        System.out.println("11. subList(1, 3): " + view);//[16, 17]
        view.set(0, 999); // Also changes numbers.
        System.out.println(" after view.set(0, 999), original: " + numbers);//[100, 999, 17, 20, 30, 40, 20]

        // 13. listIterator(index): Start at a specific cursor position.
        ListIterator<Integer>fromIndex=numbers.listIterator(2);
        System.out.print("13. listIterator(2) forward: ");
        while (fromIndex.hasNext()){
            System.out.print(fromIndex.next() + " ");//17 20 30 40 20
        }
        System.out.println();

        // 14. replaceAll(operator): Transform each element in place.
        List<Integer> transformed = new ArrayList<>(numbers);
        transformed.replaceAll(value -> value * 2);
        System.out.println("14. replaceAll(x -> x * 2): " + transformed);//[200, 1998, 34, 40, 60, 80, 40]

        // 15. sort(comparator): null means natural ascending order.
        transformed.sort(null);
        System.out.println("15. sort(null): " + transformed);//[34, 40, 40, 60, 80, 200, 1998]

        // 16. reversed(): Java 21+ reverse-order backed view.
        List<Integer> reversedView = numbers.reversed();
        System.out.println("16. reversed(): " + reversedView);//[100, 999, 17, 20, 30, 40, 20]-> [20, 40, 30, 20, 17, 999, 100]

        // The view reflects changes to existing elements in the original list.
        numbers.set(0, 777);
        System.out.println("    after original.set(0, 777), reversed view: " + reversedView);//[20, 40, 30, 20, 17, 999, 777]
    }
}
