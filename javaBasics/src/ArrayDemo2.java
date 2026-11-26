public class ArrayDemo2 {
    public static void main(String[] args){
        // =========Array Declaration, Construction & Initialization in a Single Line=========
// -> We can declare, construct & initialize an array into a single line.

// int[] a;
// a = new int[3];
// a[0] = 10;
// a[1] = 20;
// a[2] = 30;
// a[3] = 40;  --> Equivalent shortcut:
        int[] a = {10, 20, 30, 40};
        char[] ch = {'a', 'e', 'i', 'o', 'u'};
        String[] s = {"Srinu", "Ravi", "Laxmi", "Sundar"};

// -> We can extend this shortcut even for multidimensional arrays also.
        int[][] a2 = {{30, 40, 50}, {60, 70}};

// -> We can extend this shortcut even for 3D array also.

        int[][][] a3 = {{{10, 20, 30}, {40, 50}, {60}}, {{70, 80}, {90, 100}, {110}}};

/* Examples of accessing elements and exceptions from 2D array:
 int[][] a = {{10, 20, 30}, {40, 50}, {60}, {70, 80}, {90, 100}, {110}};
 System.out.println(a[2][3]);    // R.E: AIOBE (ArrayIndexOutOfBoundsException)
 System.out.println(a[0][1][0]); // 40
 System.out.println(a[1][1][0]); // 90
 System.out.println(a[3][1][2]); // R.E: AIOBE
 System.out.println(a[2][2][21]);// R.E: AIOBE
 System.out.println(a[1][1][1]); // 100
 System.out.println(a[0][0][1]); // 20
 System.out.println(a[1][0][2]); // R.E: AIOBE

 -> If we want to use shortcut compulsory we should perform declaration, construction & initialization in a single line.
 -> If we are using multiple lines we will get Compile time Error.

 int x = 10;

 int[] x;
 x = {10, 20, 30}; // X -> C.E.: Illegal start of expression.
*/

// ================length vs length()==========================

// length :-It is a final variable applicable only for arrays.
// -> It represents the size of array.

        int[] aLength = new int[10];
        System.out.println(aLength.length); // 10
// System.out.println(aLength.length()); // C.E. -> Cannot find symbol (symbol: method length(), location: class int[])


// length() :-It is a final method applicable only for String objects.
// -> It represents the no. of characters present in String.
        String str = "durga";
        System.out.println(str.length()); // 5
// -> In multidimensional arrays length variable represents only base size, but not total size.

 /* ==================Anonymous Array=======================

-> Sometimes we can create an array without name also.
-> Such type of nameless arrays are called "Anonymous arrays".
-> The main objective of anonymous array is just for instant use (not future / only one time).
-> We can create Anonymous Array as follows:
    new int[]{10, 20, 30, 40}; // ✓

    -> At the time of Anonymous Array creation we can't specify the size, otherwise we will get Compile time Error.
    new int[4]{10, 20, 30, 40}; // X -> C.E.
*/
// Passing Anonymous Array into a method:


        Sum(new int[]{10, 20, 30, 40});
        public static void Sum(int[] x){
            int total = 0;
            for (int x1 : x) {
                total = total + x1;
            }
            System.out.println("the Sum = " + total);
        }
// -> Based on our requirement we can give the name for Anonymous array, then it is no longer anonymous.
// String[] s = new String[]{"A"};
// System.out.println(s[0]); // A
// System.out.println(s[1]); // B (if index exists)


// =================Array Element Assignments=========================

// Case(1):For the primitive type arrays as array elements we can provide any type which can be promoted to declared type.
// -> Eg:- for the int type arrays, the allowed element types are byte, short, char, int. If we are providing any other type, we will get Compile-time Error.

        int[] ar8 = new int[10];
        ar8[0] = 10;
        ar8[1] = 'a';     // ✓ (char promoted to int)
        byte b8 = 10;
        ar8[2] = b8;       // ✓ (byte promoted to int)
        short s8 = 20;
        ar8[3] = s8;       // ✓ (short promoted to int)
// ar8[4] = 10L;   // X -> C.E.: incompatible types: found long, required int
// ar8[5] = 10.5;  // X -> C.E.: incompatible types: found double, required int

// For float type array, allowed element types: byte, short, char, int, long, float.
// Hierarchy: byte -> short -> int -> long -> float -> double
//             char -> (int)


// Case(2):In the case of object type arrays as array elements we can provide either declared type or its child class objects.

        Number[] numArr = new Number[10];
        numArr[0] = new Integer(10); // ✓
        numArr[1] = new Double(10.5);  // ✓

// numArr[2] = new String("durga"); // X -> C.E.: incompatible types: found String, required Number
        Object[] objArr = new Object[10];
        objArr[0] = new Object();     // ✓
        objArr[1] = new Integer(10);  // ✓
        objArr[2] = new Double(10.5); // ✓
        objArr[3] = new String("durga");// ✓


// Case(3):In the case of abstract class type arrays as array elements we can provide its child class objects.
// Number[] n = new Number[10];
// n[0] = new Integer(10); // ✓
// n[1] = new Number();    // X (Cannot instantiate the type Number because it is abstract)


// Case(4):In the case of interface type array, as array element we can provide its implementation class objects.

        Runnable[] r = new Runnable[10];
        r[0] = new Thread();         // ✓ (Thread implements Runnable)
// r[1] = new String("durga"); // X -> C.E.: incompatible types: found String, required Runnable


/* Summary Table of Allowed Element Types:
 1. Primitive type arrays      -> Any type which can be implicitly promoted to declared type.
 2. Object type arrays         -> Either declared type objects or its child class objects.
 3. Abstract class type arrays -> Its child class objects are allowed.
 4. Interface type arrays      -> Its implementation class objects are allowed.
*/

// ===================Array Variable Assignment & Promotions=======================

// Case(1):Element level promotions are not applicable at array level.
// -> Eg:- A char value can be promoted to int type, but char array (char[]) can't be promoted to int[] type.

        int[] intArr = {10, 20, 30, 40};
        char[] charArr = {'a', 'b', 'c'};
        int[] b = intArr;          // ✓
// int[] c = charArr;      X -> C.E.: incompatible types: found char[], required int[]
/* Which of the following promotions are valid:
 1) char -> int            ✓
 2) char[] -> int[]        X
 3) int -> long            ✓
 4) int[] -> long[]        X
 5) long -> int            X
 6) long[] -> double[]     X
 7) String -> Object       ✓ (child -> parent)
 8) String[] -> Object[]   ✓ (child array -> parent array)
*/
// Eg: Child type array we can assign to the parent type variable.
        String[] strArr = {"A", "B", "C"};
        Object[] parentObjArr = strArr; // ✓


// Case(2):Whenever we are assigning one array to another array, only reference variables will be reassigned, but not underlying elements. Hence types must be matched, but not sizes.
        int[] arr1 = {10, 20, 30, 40, 50, 60};
        int[] arr2 = {70, 80};
        arr1 = arr2; // ✓
        arr2 = arr1; // ✓
// ==============Array Variable Assignment & Reassignment (Continuation)===========================

        int[][] aa = new int[3][2];
        aa[0] = new int[5];
        aa[1] = new int[4];
        aa = new int[2][3];
        aa[0] = new int[2];
/*
Let's break down the execution step by step:
 1. int[][] aa = new int[3][2];
    - Creates 1 base array of size 3 (1 object).
    - Creates 3 inner arrays, each of size 2 (3 objects).
    - Total objects created so far = 4.

 2. aa[0] = new int[5];
    - Replaces the inner array at index 0 with a new array of size 5 (1 new object created).
    - The original inner array at aa[0] (size 2) loses its reference and becomes eligible for G.C. (1 object eligible).

 3. aa[1] = new int[4];
    - Replaces the inner array at index 1 with a new array of size 4 (1 new object created).
    - The original inner array at aa[1] (size 2) loses its reference and becomes eligible for G.C. (1 object eligible).

4. aa = new int[2][3];
    - Reassigns reference 'aa' to a brand-new 2D array structure.
    - Creates 1 new base array of size 2, and 2 inner arrays of size 3 (3 new objects created).
    - The ENTIRE previous 3D-like structure (the old base array, plus its inner arrays at index 0 (size 5), index 1 (size 4), and index 2 (size 2)) is completely abandoned.
    - The old base array (1 object) + remaining inner arrays (3 objects) = 4 more objects become eligible for G.C.

5. aa[0] = new int[2];
     - Replaces the first inner array of the new base array with a new array of size 2 (1 new object created).
     - The original first inner array of size 3 from the new structure is overwritten and becomes eligible for G.C. (1 object eligible).


Summary Totals:
Total Objects Created   = 4 (initial) + 1 (aa[0]) + 1 (aa[1]) + 3 (new int[2][3]) + 1 (aa[0] replacement) = 10 objects
Total Objects for G.C.  = 1 (old aa[0]) + 1 (old aa[1]) + 1 (old base array) + 2 (unreferenced inner arrays from old block) + 1 (new aa[0] replacement) + 1 (remaining old block inner array) = 7 objects

*/


// Case 3: Dimension Matching in Assignments

// -> Whenever we are performing array assignments, dimensions must be matched.
// -> i.e., in the place of single dimensional int[] array, only we should provide any single dimensional int[] array.
// -> By mistake if we are providing any other dimension, we will get Compile time Error.

        int[][] aa3 = new int[3][2];
        aa3[0] = new int[3];       // ✓
// a3[0] = new int[3][2]; // X -> C.E.: Incompatible types (found: int[][], required: int[])
// a3[0] = 20;            // X -> C.E.: Incompatible types (found: int, required: int[])
// a[0] = 10;             // X -> C.E.: Incompatible types (found: int, required: int[])

    }
}
