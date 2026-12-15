import java.net.Inet4Address;
import java.util.*;

//list,set,queue inherit the collection methode

public class CollectionMethodsDemo {
    public static void main(String[] args){
        // Collection is an interface; ArrayList provides its implementation.
        Collection<Integer>numbers=new ArrayList<>();

        // 1. add(): Add a single element.
        numbers.add(12);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);

        System.out.println("1. add: " + numbers);//[12, 2, 3, 4]

        // 2. addAll(): Add every element of another collection.
        //numbers.addAll(Arrays.asList(20,21,22));
        numbers.addAll(List.of(20,22,22));
        //numbers.addAll(Set.of(20,22,22));// dublicate are not allowed
        System.out.println("2. addAll: " + numbers);//[12, 2, 3, 4, 20, 22, 22]

        // 3. remove(): Remove one matching element.
        numbers.remove(20);
        System.out.println("3. remove(20): " + numbers);//[12, 2, 3, 4, 22, 22]

        // 4. removeAll(): Remove elements found in the given collection.
        numbers.removeAll(Arrays.asList(2,22));
        System.out.println("4. removeAll(2, 22): " + numbers);//[12, 3, 4]

        // 5. retainAll(): Keep only elements found in the given collection.
        numbers.retainAll(Arrays.asList(10,12,3));
        System.out.println("5. retainAll(10,12,3): " + numbers);//[12, 3]

        // 6. clear(): Remove all elements from a separate demonstration collection.
        Collection<Integer>toClear=new ArrayList<>(numbers);
        toClear.clear();
        System.out.println("6. clear: " + toClear);//[]

        // 7. contains(): Check whether a particular element exists.
        System.out.println("8. contains(3): "+numbers.contains(3)); //true

        // 8. containsAll(): Check whether every specified element exists.
        System.out.println("8. containsAll(12, 3): "+numbers.containsAll(Arrays.asList(12,3)));//true

        // 9. isEmpty(): Check whether the collection has no elements.
        System.out.println("9. isEmpty: " + numbers.isEmpty());//false

        // 10. size(): Count elements.
        System.out.println("10. size: " + numbers.size());//2

        // 11. iterator(): Visit elements using an Iterator.
        Iterator<Integer>iterator=numbers.iterator();
        System.out.print("11. iterator: ");
        while (iterator.hasNext()){ //Checks whether another element is available
            System.out.println(iterator.next()+ " ");//12 3
        }

        // 12. toArray(): Convert to Object[].
        Object[] objectArray=numbers.toArray();
        System.out.println("12. toArray(): "+ Arrays.toString(objectArray));//[12, 3]

        // 13. toArray(T[]): Convert to a typed Integer[].
        Integer[]integerArray = numbers.toArray(new Integer[0]);
        System.out.println("13. toArray(T[]): " +Arrays.toString(integerArray));//[12, 3]


        // 14. removeIf(): Remove elements that satisfy a predicate.
        Collection<Integer>filtered= new ArrayList<>(Arrays.asList(5,10,15,20));
        filtered.removeIf(val->val>10);
        System.out.println("14. removeIf(value > 10): " + filtered);//[5, 10]

        // 15. forEach(): Perform an action for every element.
        System.out.print("15. forEach: ");
        numbers.forEach(val->System.out.println(val+ " "));//12 3
        System.out.println();

        // 16. stream(): Create a sequential stream and process its elements.
        List<Integer>sequentialResult=numbers.stream()
                .map(val->val*2)
                .toList();
        System.out.println("16. stream (double values): " + sequentialResult);//[24, 6]

        // 17. parallelStream(): Process elements using a parallel stream.
        // forEachOrdered keeps output order stable for this demonstration.
        System.out.print("17. parallelStream: ");
        numbers.parallelStream().forEachOrdered(val->System.out.println(val+" "));//12 3
        System.out.println();

        // 18. spliterator(): Traverse elements with a Spliterator.
        System.out.print("18. spliterator: ");
        Spliterator<Integer>spliterator=numbers.spliterator();
        spliterator.forEachRemaining(val->System.out.print(val + " "));//12 3


    }
}
