public class ch3 {
    /*- Similarly, we can't override non-static method as static[cite: 21].
      - If both parent & child class methods are static then we won't to get any C.E. It seems to be overriding is happen, but it is not overriding. It is "Method-hiding"[cite: 21].
   */
    class P {
        public static void m1() {
        }
    }
    class C extends P {
        public static void m1() {
        }
    }
/*Method Hiding :-
 - All rules of Method Hiding are exactly same as overriding except the following difference.
   | method hiding | Overriding |
   | :--- | :--- |
   | 1) Both methods should be Static | 1) Both methods should be non-Static |
   | 2) Method resolution takes care by compiler based on reference type | 2) Method Resolution always takes care by JVM based on Runtime object |
   | 3) It is considered as Compile time polymorphism or static polymorphism or early binding | 3) It is considered as Runtime Polymorphism or dynamic polymorphism or late binding|
 */
    class P {
        public static void m1() {
            s.o.pln("parent");
        }
    }
    class C extends P {
        public static void m1() {
            s.o.pln("child");
        }
    }
    class Test {
        public static void main(String[] args) {
            P p = new P();
            p.m1(); // parent
            C c = new C();
            c.m1(); // child
            P p1 = new C();
            p1.m1(); // parent (based on reference, whereas in case of overriding, output is based on runtime object)
        }
    }

/*
- If both methods are non-static then it will become overriding, in this case the o/p is: parent, child, child.
Overriding w.r.t Var-arg methods :-
- We can't override a var-arg method with general method. If we are trying to override it will become overloading but not overriding.
- A var-arg method should be overridden with var-arg method only.
*/
    class P {
        public void m1(int... i) {
            s.o.pln("parent");
        }
    }
    class C extends P {
        public void m1(int i) {
            s.o.pln("child");
        }
    }
/*
- If both parent & child class methods are Var-arg then it will becomes overriding. In this case o/p is: parent, child, child.
 Overriding w.r.t Variables :-
- Overriding concept is not applicable for variables.
- Variable resolution always takes care by Compiler based on reference type. Runtime object won't to play any role in variable resolution.
 */
    class P {
        int x = 888;
    }
    class C extends P {
        int x = 999;
    }
    class Test {
        public static void main(String[] args) {
            P p = new P();
            s.o.pln(p.x); // 888
            C c = new C();
            s.o.pln(c.x); // 999
            P p1 = new C();
            s.o.pln(p1.x); // 888
        }
    }
/*
- Whether the variables are Static or non-Static there is no change in result.
Difference b/w Overloading & Overriding :-

            | Property | Overloading | Overriding |
            | :--- | :--- | :--- |
| 1) Method names | must be same] | must be same |
| 2) Arguments | must be different (at least order)| must be same (including order) |
| 3) Method Signature | must be different | must be same |
| 4) Return type | No restrictions | must be same until 1.4v but from 1.5v onwards Co-variant return types are allowed |
| 5) Private, static & final methods | Can be overloaded | Can't be overridden |
| 6) Access modifiers | No restrictions | Scope we can't decrease the scope|
| 7) Throws Clause| No restrictions | Size & level of checked exceptions we can't increase, but we can decrease. No restrictions for unchecked exceptions |
| 8) Method Resolution | Always takes care by Compiler based on reference type | Always takes care by JVM based on runtime object |
| 9) Also known as | Compile-time polymorphism, static polymorphism, Early binding | Runtime polymorphism, dynamic polymorphism, late binding |

Note:
  - In overloading we have to check only method names (must be same) & arguments (must be diff.). All remaining terms like (Return type, Throws Clause, Access modifiers e.t.c) are not required to check.
  - But in overriding we have to check each & every thing.
  - Q) Consider the following method declaration in parent class which of the following methods allowed in child class
    P: `public void m1(int i) throws IOException`
         - 1) `public void m1(int i)` -> Overriding
         - 2) `public void m1() throws Exception` -> Overloading
         - 3) `public static void m1(double d) throws IOException` -> Overloading
         - 4) `public int m1(int i)` -> C.E. X
         - 5) `public synchronized void m1(int i) throws Exception` -> C.E. X
         - 6) `public static void m1(int... i) throws Exception` -> Overloading
         - 7) `public native abstract void m1() throws Exception` -> C.E. X

         - Poly -> many, morphs -> forms i.e. polymorphism means many forms.
         - We can use same name to represent multiple forms in polymorphism.
         - In overriding we can have a method with one type of implementation in parent, but different type of implementation in child class.
         - There are 2 types of polymorphism:
         - Compile time polymorphism
    - Ex: Overloading, Method Hiding
            - Run-time polymorphism
    - Ex: Overriding
            - 3 pillars of Oops: Inheritance (Code Reusability), Encapsulation (Security), Polymorphism.

    Funny definition of polymorphism :-
            - A boy uses the word FRIENDSHIP to starts love, but girl uses the same word to ends. Same word but different attitudes. This behaviour is nothing but polymorphism.
 */
    class Base {
        static int x = 10;
        static {
            m1();
            s.o.pln("FSB");
        }
        public static void main(String[] args) {
            m1();
            s.o.pln("main method");
        }
        public static void m1() {
            s.o.pln(y);
        }
        static int y = 20;
    }

/*
Process : Whenever we are trying to execute a Java class first that class file should be loaded, at the time class loading the following actions will be performed automatically:
      1) Identification of static members from top to bottom (1 to 6).
      2) Execution of static variable assignments & static blocks from top to bottom (7 to 12).
      3) Execution of main method (13 to 15).
    Read Indirectly Write only state (RIWOS) :If a variable is in Read Indirectly write only state then we can't perform read operation directly otherwise we can get Compile-time Error saying "Illegal Forward Reference.
 */
    class Test {
        static {
            s.o.pln(x);
            System.exit(0);
        }
        static int x = 10;
    }
/*Static block :-
      - At the time of Class loading if we want to perform any activity we have to define that activity inside static block because static blocks will be executed at the time of class loading.
      - Within a class we can take any no. of static blocks but all these static blocks will be executed from top to bottom.
      - Ex (1):
            - After loading JDBC driver class we have to register driver with driver manager but every Driver class contains a static method to perform this activity at the time of Driver class loading automatically we are not responsible to perform register explicitly.
      - Ex (2): Advantage:
            - At the time of class loading we have to load the corresponding native libraries, hence we can define this step inside static block.
 */
    class Native {
        static {
            System.loadLibrary("native library path");
        }
    }
}

}