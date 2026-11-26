public class Variables {
    public  static  void main(String[] args){

// -> Based on the type of value represented by a variable, all variables are divided into 2 types:
//    (i) Primitive variables
//    (ii) Reference variables

// (1) Primitive Variables:Can be used to represent primitive values.
        int x_prim = 10;

// (2) Reference variables:Can be used to refer objects.
        Student s = new Student();
// ('s' is a reference variable pointing to a Student object)


// -> Based on the purpose & position of declaration, all variables are divided into 3 types:
//    (i) Instance variables
//    (ii) Static variables
//    (iii) Local variables


/* ===============(i) Instance Variable===========================

 -> If the value of a variable is varied from object to object, such type of variables are called instance variable.
 -> For every object, a separate copy of instance variable will be created.
 -> The scope of instance variables is exactly same as the scope of the objects because instance variables will be created at the time of object creation & destroyed at the time of object destruction.
 -> Instance variables will be stored as the part of objects.
 -> Instance variables should be declared directly inside the class, but outside of any method or block or constructor.
 -> Instance variables cannot be accessed from static area directly, we can access by using object reference.
 -> But from instance area, we can access instance members directly.
 -> Instance variables are also known as "object level variables" or "attributes".
*/
// Ex!
        class TestInstance {
            int x = 10; // Instance variable
            public static void main(String[] args) {
                // System.out.println(x); // C.E.: non-static variable x cannot be referenced from a static context
                TestInstance t = new TestInstance();
                System.out.println(t.x); // ✓ 10 (Accessing via object reference)
            }
            public void m1() {
                System.out.println(x); // ✓ 10 (Accessing directly from instance area)
            }
        }

// -> For the instance variables, it is not required to perform initialization explicitly; JVM will provide default values.
// Ex:-
        class TestDefaultInstance {
            String s;
            int z;
            boolean b;

            public static void main(String[] args) {
                TestDefaultInstance t = new TestDefaultInstance();
                System.out.println(t.s); // null
                System.out.println(t.z); // 0
                System.out.println(t.b); // false
            }
        }


/* =================(ii) Static Variables=========================
 -> If the value of a variable is not varied from object to object, then it is never recommended to declare that variable at object level. We have to declare such type of variables at class level by using 'static' modifier.
 -> In the case of instance variables, for every object a separate copy will be created, but in the case of static variable, single copy will be created at class level & the copy will be shared by all objects of that class.
 -> Static variables will be created at the time of class loading & destroy at the time of class unloading. Hence the scope of the static variable is exactly same as the scope of the class.
 -> Static variables should be declared inside the class directly (but outside of any method or block or constructor) with static modifier.
*/
// Ex:-
        class Student {
            String name;
            int rollno;
            static String collegeName = "durga"; // Static variable
        }


// Note: Java Test execution process is:
// 1. Start JVM
// 2. Create main Thread
// 3. Locate Test class
// 4. Load Test class -> Static variables creation
// 5. Execute main() method of Test class
// 6. Unload Test class -> Static variables destruction
// 7. Destroy main Thread
// 8. ShutDown JVM

// -> Static variables can be accessed either by using class name or by using object reference, but recommended to use class name.
// -> With in the same class event it's not required to use class name, also we can access directly.

// Ex.
        class TestStatic {
            static int x = 10;

            public static void main(String[] args) {
                TestStatic t = new TestStatic();
                System.out.println(TestStatic.x); // ✓ 10 (Recommended)
                System.out.println(t.x);          // ✓ 10 (Using object reference)
                System.out.println(x);            // ✓ 10 (Direct access within same class), acess from static area
            }

            public static void m1() {
                System.out.println(x);            // ✓ 10  acess from instance area
            }
        }

/* Instance Variables vs. Static Variables Behavior
-> If we performing any change for instance variables these changes wont be reflected for the remaining objects, because, for every object a separate copy of instance variables will be there.
-> But, if we are performing any change to the static variable, these changes will be reflected for all objects because we are maintaining a single copy.
*/


// =================(iii) Local Variables=========================
/*
-> To meet temporary requirements of the programmer sometimes we have to create variables inside method or block or constructor. Such type of variables are called local variables.
-> it also known as stack variables or automatic variables or temporary variables.
-> it will be stored inside a Stack.
-> it can be created while executing the block in which we declared it & destroyed once the block completed. Hence, the scope of local variable is exactly same as the block in which we declared it.
*/

        class TestLocalScope {
            public static void main(String[] args) {
                int i = 0;
                for (int j = 0; j < 3; j++) {
                    i = i + j;
                }
                // System.out.println(i + "---" + j);
                // C.E.: Can't find symbol
                // symbol: variable j
                // location: class Test
            }
        }


// ===============Initialization of Local Variables===========================

/*
-> For the local variables JVM won't provide any default values. Compulsory we should perform initialization explicitly, before using that variable.
*/

// Eg:- (1)
        class TestLocalInit1 {
            public static void main(String[] args) {
                int x;
                System.out.println("Hello"); // ✓ (x is not used, so no error)
            }
        }

        class TestLocalInit2 {
            public static void main(String[] args) {
                int x;
                // System.out.println(x);
                // C.E.: Variable x might not have been initialized
            }
        }

// Eg:- (2) Conditional initialization issue
        class TestLocalInit3 {
            public static void main(String[] args) {
                int x;
                if (args.length > 0) {
                    x = 10;
                }
                // System.out.println(x);
                // C.E.: Variable x might not have been initialized
            }
        }

// Eg:- (3) Fully initialized with if-else
        class TestLocalInit4 {
            public static void main(String[] args) {
                int x;
                if (args.length > 0) {
                    x = 10;
                } else {
                    x = 20;
                }
                System.out.println(x); // ✓ (Prints 10 or 20 depending on args)
            }
        }

/*
Note:
-> It is not recommended to perform initialization of local variables inside logical blocks because there is no guarantee execution of these blocks at runtime.
-> It is highly recommended to perform initialization for the local variables at the time of declaration, at least with default values.
*/


// ===============Applicable Modifiers for Local Variables===========================

/*
-> The only applicable modifier for the local variables is "final".
-> If we are using any other modifier we will get Compile-time Error.
*/

        class TestLocalModifiers {
            public static void main(String[] args) {
                // private int x = 10;   // C.E.: Illegal Start of Expression
                // public int x = 10;    // C.E.: Illegal Start of Expression
                // protected int x = 10; // C.E.: Illegal Start of Expression
                // static int x = 10;    // C.E.: Illegal Start of Expression
                final int x = 10;        // ✓
            }
        }

// ===============Uninitialized Arrays & Default Values===========================

        class TestUninitializedArray {
            int[] a; // Reference variable created, but object not created -> default value is null

            public static void main(String[] args) {
                TestUninitializedArray t = new TestUninitializedArray();
                System.out.println(t.a); // null

                // System.out.println(t.a[0]);
                // R.E.: NullPointerException (NPE) because t.a is null
            }
        }

/*
--- Instance Level ---
int[] a;                  -> System.out.println(obj.a);    -> null
int[] a = new int[3];     -> System.out.println(obj.a);    -> [I@1a2f43
                             System.out.println(obj.a[0]); -> 0

--- Static Level ---
static int[] a;           -> S.o.p(a);    -> null
                             S.o.p(a[0]); -> NullPointerException (NPE)
static int[] a = new int[2]; -> S.o.p(a);    -> [I@1234
                                S.o.p(a[0]); -> 0

--- Explanation ---
int[] a;             -> here the array (i.e object) reference is created but its not initialized (i.e object is not created). So JVM provides null value to the variable a.
int[] a = new int[3];-> here because of new operator we are creating an object and JVM by default provides '0' value in array.

--- Local Level ---
int[] a;             -> S.o.p(a);    -> C.E.: variable a might not have been initialized
int[] a = new int[3];-> S.o.p(a);    -> [I@1234
                        S.o.p(a[0]); -> 0

Note:
-> Once an array is created all its elements are always initialized with default values irrespective whether it is Static or Instance or Local array.
*/
    }
}
