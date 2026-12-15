import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//Maintains insertion order.
//Allows duplicate elements.
//Supports index-based access.
//Allows null values.
//Automatically increases its internal capacity when necessary.
//Is not synchronized by default.
public class ArrayListMethodsDemo {
    public static void main(String[] args){
        // 1. Default constructor: empty ArrayList with default capacity behavior.
        ArrayList<Integer> list = new ArrayList<>();
        // 2. Declare using the List interface (recommended when ArrayList-only methods aren't needed).
        List<Integer> list2 = new ArrayList<>();
        // 3. Constructor with initial capacity (NOT initial size).
        ArrayList<Integer> list3 = new ArrayList<>(20);
        // 4. Constructor from an existing collection.
        ArrayList<Integer> list4 = new ArrayList<>(Arrays.asList(10, 20, 30));

        System.out.println("Constructor from collection: " + list4);//[10, 20, 30]
        System.out.println("Empty lists sizes: " + list2.size() + ", " + list3.size());// 0, 0

        // add(E): Append values; duplicates are allowed and order is retained.
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(20);
        System.out.println("After add: " + list);//[10, 20, 30, 20]

        // add(index, E): Insert at index 1, shifting later values right.
        list.add(1, 15);
        System.out.println("After add(1, 15): " + list);//[10, 15, 20, 30, 20]

        // get(index): Read an element.
        System.out.println("get(1): " + list.get(1));//15

        // set(index, E): Replace the element at index 0.
        Integer oldValue = list.set(0, 100);
        System.out.println("After set(0, 100): " + list + "; old value = " + oldValue);//[100, 15, 20, 30, 20]; old value = 10

        // remove(index): Remove element at index 2, shifting remaining values left.
        Integer removed = list.remove(2);
        System.out.println("After remove(2): " + list + "; removed = " + removed);//[100, 15, 30, 20]; removed = 20

        // ensureCapacity(int): Reserve space for at least 100 elements.
        // Capacity is internal storage; this does not add elements.
        list.ensureCapacity(100);
        System.out.println("After ensureCapacity(100), size: " + list.size());//4

        // trimToSize(): Request reduction of internal capacity to current size.
        // Does not remove any elements.
        list.trimToSize();
        System.out.println("After trimToSize(), elements: " + list);//[100, 15, 30, 20]

        // clone(): Shallow copy; cast required because clone() returns Object.
        @SuppressWarnings("unchecked")
                ArrayList<Integer>copy=(ArrayList<Integer>) list.clone();
        copy.add(999);
        System.out.println("Original after changing clone: " + list);//[100, 15, 30, 20]
        System.out.println("Clone after adding 999: " + copy);//[100, 15, 30, 20, 999]

        // size(): Number of stored elements, not allocated capacity.
        System.out.println("size(): " + list.size());//4


    }
}
