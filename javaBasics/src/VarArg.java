public class VarArg {
    public static void main(String[] args){
        // ==============Var-arg Methods (1.5 Version)==========

/*
-> Until 1.4 version we can't declare a method with variable no. of arguments. If there is any change in no. of arguments compulsory
 we should declare a new method. This approach increases length of the code & reduces readability.[cite: 49]
-> To resolve these problem Sun people introduced var-arg method in 1.5 version. Hence from 1.5 version onwards we can declare
a method with variable no. of arguments. Such type of methods are called var-arg methods.[cite: 49]
-> We can declare var-arg method as follows:[cite: 49]
   m1(int... x)[cite: 49]
-> We can invoke this method by passing any no. of int values including zero no. also.[cite: 49]
   Ex![cite: 49]
   m1();         // ✓[cite: 49]
   m1(10, 20);   // ✓[cite: 49]
   m1(10);       // ✓[cite: 49]
   m1(10, 20, 30, 40); // ✓[cite: 49]
*/

        class TestVarArg1 {
            public static void m1(int... x) {
                System.out.println("var-arg method");[cite: 51]
            }

            public static void main(String[] args) {
                m1();[cite: 51]
                m1(10);[cite: 51]
                m1(10, 20);[cite: 51]
                m1(10, 20, 30, 40);[cite: 51]
            }
        }

/*
-> Internally var-arg method is implemented by using single dimensional arrays concept. Hence within the var-arg method we can
8differentiate arguments by using index.[cite: 51]
*/

        class TestSumVarArg {
            public static void Sum(int... x) {
                int total = 0;
                for (int y : x) {
                    total = total + y;[cite: 52]
                }
                System.out.println("the Sum: " + total);[cite: 52]
            }

            public static void main(String[] args) {
                Sum();              // The Sum: 0[cite: 52]
                Sum(10, 20);        // The Sum: 30[cite: 52]
                Sum(10, 20, 30);    // The Sum: 60[cite: 52]
                Sum(10, 20, 30, 40);// The Sum: 100[cite: 52]
            }
        }


// ============Cases on Var-arg Methods==============================
/*
-> Which of the following var-arg method declarations are valid?
   1) m1(int... x)    -> ✓
   2) m1(int x...)    -> X
   3) m1(int ...x)    -> ✓
   4) m1(int, ...x)   -> X
   5) m1(int ...x)    -> X

Case 2:We can mix var-arg parameter with normal parameters also.[cite: 53]
   Ex:- m1(int x, String... y) -> ✓

Case 3:If we are mixing var-arg parameter with general parameter, then var-arg parameter should be last parameter.[cite: 53]
   Ex:- m1(int... x, String y) -> X

Case 4:In any var-arg method we can take only one var-arg parameter.[cite: 53]
   Ex:- m1(int... x, String... y) -> X
*/


// Var-arg Method Overloading & Priority
/*
Case 5:
*/
        class TestOverload {
            public static void m1(int i) {
                System.out.println("General method");
            }

            public static void m1(int... i) {
                System.out.println("var-arg method");
            }

            public static void main(String[] args) {
                m1();     // var-arg method
                m1(10);   // General (int)
                m1(10, 20); // var-arg method
            }
        }

/*
-> A general var-arg method will get least priority i.e., if no other method matched then only var-arg method will get chance.
This is similar to default case inside switch.
*/

        class TestArrayVarArgConflict {
            public static void m1(int[] x) {
                System.out.println("int[]");
            }

    /*
    public static void m1(int... x) {
        System.out.println("int...");
    }
    C.E.: Cannot declare both m1(int[]) and m1(int...) in Test.
    */
        }



// Var-arg vs Single Dimensional Arrays

/*
Case 1:
-> Wherever single dimensional array present we can replace with var-arg parameter.
   Ex:- m1(int[] x) => m1(int... x)  -> ✓
        main(String[] args) => main(String... args) -> ✓

Case 2:
-> Wherever var-arg parameter present we can't replace with single dimensional array.
   Ex:- m1(int... x) => m1(int[] x)  -> X
*/
    }
}
