public class ArrayDemo {
    public static void main(String[] args){
        //declarations
        //1-D
        int []a;
        int a1[];
        int []a2;

        //int [6]b; at the time declaration we cant specify the size

        //2-D
        int[][]b;
        int [][]b2;
        int b3[][];
        int []b4[];

        //3-D
        int [][][]c;
        int c1[][][];
        int []c2[][];
        int [][]c3[];

        // multiple array variables declared in a single line:

        int[] x, y; // x -> 1, y -> 1
        int[] x1[], y1; // x1 -> 2, y1 -> 1
        int[] []x3, y3; // x3 -> 2, y3 -> 2
        int[] []x2, y2[]; // x2 -> 2, y2 -> 3

        //int[] []x4, []y4; // x4 -> 2, y4 -> 3, C.E. (Compile Error)

// Note: If we want to specify the dimension before the variable, it is possible only for the first variable.
//      int[] []p, []b;
//             ^    ^
//   Allowed     Not allowed


// ==========================================
// Array Construction in Java (Part 1)
// ==========================================

// -> Every array in Java is an object, hence we can create by using new operator.
        int[] ar = new int[3];

// -> For every array type corresponding classes are available, but these classes are not applicable for programmer level.
// Array type       | Corresponding classname
// int[]            | [I@-----
// int[][]          | [[I@-----
// double[]         | [D@-----
// ...              | ...

// -> At the time of construction compulsory one should specify the size otherwise we will get C.E.
// int[] a = new int[]; // X -> C.E.
        int[] ar1 = new int[3];

// -> It is legal to have an array with size 0 in Java.
        int[] ar2 = new int[0]; // ✓

// -> If we are specifying array size as -ve int value, we will get Runtime Exception saying -> NegativeArraySizeException.
// int[] a = new int[-6]; // R.E.! NegativeArraySizeException


// -> To specify array size the allowed data-types are byte, short, int, char. If we are using any other type we will get C.E.
        int[] ar3 = new int['a']; // a = 97, A = 65 -> ✓

        byte bl = 10;
        int[] ar4 = new int[bl]; // ✓

        short s = 20;
        int[] a3 = new int[s]; // ✓

// int[] a = new int[10L]; // X -> C.E.
// int[] a = new int[10.5]; // X -> C.E.

// Note:
// Valid data-type hierarchy for array size:
// byte -> short -> int -> long -> float
//                 char ->         double
//                                  C.E. X

// -> The max. allowed array size in java is 2147483647 (max value of int datatype).

// ==========================================
// Creation of 2D-Arrays

// -> In Java multi-dimensional arrays are not implemented in matrix form. They are implemented by using "Array of Array Concept".
// -> The main advantage of this approach is memory utilization will be improved.

        int[][] ar5 = new int[3][]; // 3 row
        ar5[0] = new int[2]; //length of 1st row is 2  1st row have 2 box
        ar5[1] = new int[1];
        ar5[2] = new int[3];

// Note:- In C++, ...

// ==========================================
// Creation of 3D-Arrays & Valid Declarations

        int[][][] ar6 = new int[3][][]; // 3 row
        ar6[0] = new int[3][]; //1st row have 3 box
        ar6[0][0] = new int[0];
        ar6[0][1] = new int[2]; //1st row ka 2nd box have 2 box
        ar6[0][2] = new int[3];
        ar6[1] = new int[2][2]; // 2nd row have 2 box and eaxh box have 2 box

// Q:- Which of the following array declarations are valid?
// 1) int[] a = new int[];             // X (C.E.)
// 2) int[][][] a = new int[2][3][];     // ✓
// 3) int[][][] a = new int[3][][3];     // X (C.E.)
// 4) int[][][] a = new int[.][][2];     // X (C.E.)
// 5) int[][][] a = new int[3][4][5];    // ✓
// 6) int[][][] a = new int[3][4][];     // ✓
// 7) int[][][] a = new int[3][][5];     // X (C.E.)


// ====================Array Initialization & Default Values======================

// -> Whenever we are creating an array automatically every element is initialized with default values.
        int[] aEx = new int[3];
        System.out.println(aEx);      // [I@3e25a5 (hashcode)
        System.out.println(aEx[0]);   // 0

// Note! Whenever we are trying to print any object reference, internally toString() will be called which is implemented as follows:
// classname@hexadecimal_string_of_hashcode.


// ==============2D Array Initialization Examples============================
        int[][] a2Ex = new int[3][3];
        System.out.println(a2Ex);         // [[I@-----
        System.out.println(a2Ex[0]);      // [I@4567
        System.out.println(a2Ex[0][0]);   // 0

        int[][] a3Ex = new int[3][];
        System.out.println(a3Ex);         // [[I@-----
        System.out.println(a3Ex[0]);      // null
// System.out.println(a3Ex[0][0]); // R.E: NullPointerException (NPE)


// ==================Customizing Array Values & Out of Bounds========================
// -> Once we created an array every element is by default initialized with default values. If we are not satisfied with those default values then we can override those with our customized values.

        int[] aCustom = new int[5];
        aCustom[0] = 10;
        aCustom[1] = 20;
        aCustom[3] = 40;
// aCustom[50] = 50;  // R.E: ArrayIndexOutOfBoundsException (AIOBE)
// aCustom[-50] = 60; // R.E: ArrayIndexOutOfBoundsException (AIOBE)
// aCustom[10.5] = 30;// C.E:- incompatible types: found double, required int

// Note:-
// -> If we are trying to access an array with out of range index we will get Runtime Exception saying "AIOBE".
    }
}
