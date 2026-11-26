public class Modifiers {
    public static void main(String[] args){
        // ==========================================
// Declarations & Access Modifiers
// ==========================================

/*
Topics:
1. Java Source File Structure
2. Class modifiers
3. Member modifiers
4. Interfaces
*/


// ==========================================
// Java Source File Structure
// ==========================================

/*
-> A Java program can contain any no. of classes, but at most one class can be declared as public. If there is a public class the name of the program & name of public class must be matched otherwise we will get Compile-time Error.
-> If there is no public class then we can use any name as Java Source file name, there are no restrictions.
*/

// Ex 1:
        class A {
        }

        class B {
        }


// --- Rules and Cases for Source Files & Public Classes ---

/*
Case 1: If there is no public class then we can use any name as Java Source file name.
   - A.java -> ✓
   - B.java -> ✓
   - C.java -> ✓
   - Durga.java -> ✓

Case 2: If class B declared as public & the program name is A.java, then we will get Compile-time Error saying:
   "Class B is public should be declared in a file named B.java"

Case 3: If we declare both A & B classes as public & name of the program is B.java, then we will get Compile-time Error saying:
   "Class A is public should be declared in a file named A.java"
*/


// --- Executing Multiple Classes with main() ---

        class A_Main {
            public static void main(String[] args) {
                System.out.println("A class main method");
            }
        }

        class B_Main {
            public static void main(String[] args) {
                System.out.println("B class main method");
            }
        }

        class C_Main {
            public static void main(String[] args) {
                System.out.println("C class main method");
            }
        }

        class D_Main {
        }

/*
If saved as: Durga.java
Compilation: javac Durga.java
Produces separate .class files:
- A.class
- B.class
- C.class
- D.class

Execution:
- java A_Main -> o/p: A class main method
- java B_Main -> o/p: B class main method
- java C_Main -> o/p: C class main method
- java D_Main -> R.E.: NoSuchMethodError: main
- java Durga  -> R.E.: NoClassDefFoundError: Durga (unless Durga class actually exists)
*/

/*
-> It is not recommended to declare multiple classes in a single source file, it is highly recommended to declare only one class per source file and the name of the program keep same as class name.
*/


// ==========================================
// Difference b/w #include & import Statement
// ==========================================

/*
-> In C language #include: all the specified header files will be loaded at the time of include statement only irrespective of whether we are using those header files or not. Hence this is Static loading.
-> But in the case of Java language import statement: no file will be loaded at the time of import statement. In the next lines of code when ever we are using a class at that time only the corresponding class file will be loaded. This type of loading is called dynamic loading or load on demand or load on fly.
*/


// ==========================================
// Import Statements & Fully Qualified Names
// ==========================================

/*
Case 3: Which of the following import statements are valid?
   1) import java.util;       // X
   2) import java.util.Al.*;  // X (Note: case sensitivity / syntax error)
   3) import java.util.*;     // ✓
   4) import java.util.AL;    // ✓ (or specific class name)

Case 4: Consider the Code:
*/
        class MyRemoteObject extends java.rmi.server.RemoteObject {
        }
/*
-> The code compiles fine even though we are not using import statement because we used Fully Qualified Name.

Note:
-> Whenever using Fully Qualified name it is not required to use import statement. Whenever we are using Fully Qualified name it improves readability of the code & reduces length of the code.
*/

/*
Ex: Ambiguity Problem with multiple imports
*/
// import java.util.*;
// import java.sql.*;

        class TestAmbiguity {
            public static void main(String[] args) {
                // Date d = new Date(); // C.E.: Reference to Date is ambiguous (Date is available in both java.util & java.sql)
            }
        }

/*
Note:
-> Even in List case also we will get the same ambiguity problem because it is available in both util & sql packages.
*/

/*
Case 5: Order of Import Resolution
While resolving class names compiler will give the precedence in the following order:
   1. Explicit class import (e.g., import java.util.ArrayList;)
   2. Classes present in current working directory
   3. Implicit class import (e.g., import java.util.*;)
*/


// ==========================================
// Using ArrayList with and without Import
// ==========================================

        class TestArrayList {
            public static void main(String[] args) {
                // ArrayList l = new ArrayList(); // C.E.: Cannot find symbol (Symbol: class ArrayList, Location: class Test)

                // Solution 1: Using Fully Qualified Name
                java.util.ArrayList l1 = new java.util.ArrayList();

                // Solution 2: Using Import Statement
            }
        }

/*
import java.util.ArrayList;

class TestArrayListImport {
    public static void main(String[] args) {
        ArrayList al = new ArrayList(); // ✓
    }
}
*/


// ==========================================
// Types of Import Statements
// ==========================================

/*
-> There are 2 types of import statements:
   1. Explicit class import
   2. Implicit class import

   - Explicit class import:
     Ex: import java.util.ArrayList;
     -> This type of import is highly recommended to use because it improves readability of the code.

   - Implicit class import:
     Ex: import java.util.*;
     -> It is never recommended to use this type of import because it reduces readability of the code.
     -> Best suitable for- programmer convenience.
*/
        // ==========================================
// Class Modifiers
// ==========================================

/*
-> Whenever we are writing our own Java class compulsory we have to provide some information about our class to the JVM like:
   1) whether our class accessable from any where or not.
   2) whether child class creation is possible for our class or not.
   3) whether instantiation is possible or not etc.
-> We can specify this information by declaring with appropriate modifier.
-> The only applicable modifiers for top-level classes are:
   1) public
   2) <default>
   3) final
   4) abstract
   5) strictfp
-> If we are using any other modifier we will get Compile-time Error saying "modifier xxxxx not allowed here".
*/

// Ex:-
/*
private class Test { // X -> C.E.: modifier private not allowed here
    public static void main(String[] args) {
        int x = 0;
        for (int y = 0; y < 3; y++) {
            x += y;
        }
        System.out.println(x);
    }
}
*/

/*
-> But for the inner classes the following modifiers are allowed:
   1) public
   2) <default>
   3) final
   4) abstract
   5) strictfp
   6) private
   7) protected
   8) static

Ex:-
class Outer {
    private class A {
    }
    static class B {
        public static void main(String[] args) {
            System.out.println(76);
        }
    }
}
*/


// ==========================================
// Access Specifiers Vs Access Modifiers
// ==========================================

/*
-> In old languages like C & C++, public, private, protected & default are considered as access specifiers & all the remaining like final, static are considered as access modifiers.
-> But in Java there is no such type of division all are considered as access modifiers.
*/


// ==========================================
// Public Classes
// ==========================================

/*
-> If a class declared as the public then we can access that class from any where.

Ex:-
package pack1;
public class A {
    public void m1() {
        System.out.println("Hello");
    }
}
*/

// Usage in another package:
/*
package pack2;
import pack1.A;

class B {
    public static void main(String[] args) {
        A a = new A();
        a.m1();
    }
}
*/

/*
-> If we are not declaring Class A as public, then we will get Compile-time Error while compiling B class, saying "pack1.A is not public in pack1; cannot be accessed from outside package".
*/


// ==========================================
// Default Classes
// ==========================================

/*
-> If a class declared as default then we can access that class only within that current package i.e. from outside of the package we can't access.
*/


// ==========================================
// Final Modifier
// ==========================================

/*
-> Final is the modifier applicable for classes, methods & variables.
-> If a method declared as the final then we are not allowed to override that method in the child class.

Ex:-
class P {
    public void property() {
        System.out.println("money + Gold + Land");
    }
    public final void marry() {
        System.out.println("Subba laxmi");
    }
}

class C extends P {
    public void marry() { // X -> C.E.: marry() in C cannot override marry() in P; overridden method is final
        System.out.println("Kajal / Disha / etc");
    }
}
*/

/*
-> If a class declared as the final then we can't create child class.

Ex:-
final class P {
}
class C extends P { // X -> C.E.: cannot inherit from final P
}
*/

/*
-> Every method present inside a final class is always final by default, but every variable present in final class need not be final.
-> The main advantage of final keyword is we can achieve security as no one is allowed to change our implementation.
-> But the main disadvantage of final keyword is we are missing key benefits of OOP's inheritance & polymorphism (overriding). Hence, if there is no specific requirement never recommended to use final keyword.
*/


// ==========================================
// Abstract Modifier
// ==========================================

/*
-> Abstract is the modifier applicable for classes & methods but not for variables.

--- Abstract Methods ---
-> Even though we don't know about implementation still we can declare a method with abstract modifier. i.e. abstract methods can have only declaration but not implementation. Hence, every abstract method declaration should compulsory ends with ';'.

Ex:-
// public abstract void m1() {} // X -> C.E.: abstract methods cannot have body
public abstract void m2();      // ✓

-> Child classes are responsible to provide implementation for parent class abstract methods.

Ex:-
abstract class Vehicle {
    public abstract int getNoOfWheels();
}

class Bus extends Vehicle {
    public int getNoOfWheels() {
        return 6;
    }
}

class Auto extends Vehicle {
    public int getNoOfWheels() {
        return 3;
    }
}

-> By declaring abstract methods in parent class we can define guidelines to the child classes which describes the methods those are to be implemented by child classes.
*/

/*
-> Abstract modifier never talks about implementation. If any modifier talks about implementation then it is always illegal combination with abstract.
-> The following are various illegal combinations of modifiers for methods:
   - abstract + final (X)
   - abstract + static (X)
   - abstract + synchronized (X)
   - abstract + native (X)
   - abstract + strictfp (X)
   - abstract + private (X)
*/

        // ==========================================
// Abstract Methods (Cont.) & Illegal Combinations
// ==========================================

/*
-> Illegal combinations of modifiers for abstract methods:
   - abstract + final (X)[cite: 118]
   - abstract + static (X)[cite: 112]
   - abstract + synchronized (X)[cite: 112]
   - abstract + native (X)[cite: 112]
   - abstract + strictfp (X)[cite: 112]
   - abstract + private (X)[cite: 112, 122]
*/


// ==========================================
// Abstract Class
// ==========================================

/*
-> For any Java class, if we don't want instantiation then we have to declare that class as abstract, i.e., for abstract classes instantiation (creation of object) is not possible[cite: 113].

Ex:-
abstract class Test {
}

// Test t = new Test(); // X
// C.E.: Test is abstract; cannot be instantiated[cite: 113]
*/


// ==========================================
// Abstract Class Vs Abstract Method
// ==========================================

/*
-> If a class contains at least one abstract method then compulsory that class should be declared as abstract otherwise we will get Compile-time Error because the implementation is not complete & hence can't create an object[cite: 116].
-> Even though class doesn't contain any abstract method still we can declare the class as abstract, i.e., abstract class can contain zero no. of abstract method[cite: 116].
   Ex:- HttpServlet, this class doesn't contain any abstract method but still it is declared as abstract[cite: 116].

Ex:-
// 1)
class Test {
    public abstract void m1(); // X
}
// C.E.: missing method body, or declare abstract[cite: 116]

// 2)
class Test {
    public abstract void m1(); // X
}
// C.E.: Test is not abstract and does not override abstract method m1() in Test[cite: 117]

// 3)
abstract class Test {
    public abstract void m1();
    public abstract void m2();
}

class SubTest extends Test {
    // public abstract void m1(); // X if not abstract or missing body
}
// C.E.: SubTest is not abstract and does not override abstract method m1() in Test[cite: 118]
*/

/*
-> We can handle these Compile-time Error either by declaring SubTest as abstract or by providing implementation for m1()[cite: 118].

Note:
-> The usage of abstract methods, abstract class & interfaces are recommended & it is always good programming practice[cite: 118].
*/


// ==========================================
// Abstract Vs Final
// ==========================================

/*
-> Abstract methods have to override in child classes to provide implementation, whereas final methods can't be overridden. Hence, abstract final combination is illegal combination for methods[cite: 118].
-> For abstract classes we should create child classes to provide proper implementation, but for final classes we can't create child class. Hence, abstract final combination is illegal for classes[cite: 118].
-> Final class can't have abstract methods whereas abstract class can contain final methods[cite: 119].

Ex:-
// Final class with abstract method (Illegal):
final class A {
    abstract void m1(); // X[cite: 119]
}

// Abstract class with final method (Legal):
abstract class A {
    public final void m1() {} // ✓[cite: 119]
}
*/


// ==========================================
// Strictfp Modifier (Strict Floating Point)
// ==========================================

/*
-> strictfp (lower case) modifier -> (strict floating point)[cite: 119]
-> strictfp is the modifier applicable for methods & classes but not for variables[cite: 119].
-> If a method declared as strictfp, all floating-point calculations in that method has to follow IEEE 754 standard so that we will get platform independent results[cite: 119, 120].
-> strictfp always talks about implementation, whereas abstract method never talks about implementation. Hence strictfp - abstract method combination is illegal combination for methods[cite: 119].
-> If a class declared as strictfp then every concrete method in that class behaves as strictfp.
-> abstract - strictfp combination is legal for classes but illegal for methods[cite: 120].

Ex:-
abstract strictfp class Test {
    // public abstract strictfp void m1(); // X (invalid)[cite: 120]
}
*/


// ==========================================
// Member (Variables, Methods) Modifiers
// ==========================================

/*
1) public members :-
   -> If we declare a member as public then we can access that member from anywhere but corresponding class should be visible (public). i.e., Before checking member visibility we have to check class visibility[cite: 120, 121].

Ex:-
// Package pack1;
class A {
    public void m1() {
        System.out.println("Hi");
    }
}

// Package pack2;
// import pack1.A;
class B {
    public static void main(String[] args) {
        A a = new A();
        a.m1(); // X[cite: 121]
    }
}
*/
/*
-> Even though m1() method is public, we can't access m1() from outside of pack1 because the corresponding class A is not declared as public. If both are public then only we can access[cite: 121].
*/

/*
2) default members :-
   -> If a member declared as default, then we can access that member only within the current package & we can't access from outside of the package. Hence, default access is also known as package level access[cite: 121, 122].
*/

/*
3) private members :-
   -> If a member declared as private then we can access that member only within the current class[cite: 122].
   -> Abstract methods should be visible in child classes to provide implementation whereas private methods are not visible in child classes. Hence private-abstract combination is illegal for methods[cite: 122].
*/

/*
4) protected members :- (Ext must misunderstood modifier in java)[cite: 122]
   -> If a member declared as protected then we can access that member within the current package anywhere but outside package only in child classes[cite: 122].
   -> Protected = default + kids of an another package (only child reference)[cite: 122].
   -> Within the current package we can access protected members either by parent reference or by child reference[cite: 122].
   -> But from outside package we can access protected members only by using child reference. If we are trying to use parent reference we will get C.E[cite: 122].
*/
        // ==========================================
// Protected Members (Cont.) & Access Summary Table
// ==========================================

/*
Ex:-
package pack1;
public class A {
    protected void m1() {
        System.out.println("The most misunderstood modifier in java");
    }
}

class B extends A {
    public static void main(String[] args) {
        // ...
    }
}
*/

/*
-> The most restricted modifier is "private".
-> The most accessible modifier is "public".
   private < default < protected < public

-> The recommended modifier for variables is private.
-> The recommended modifier for methods is public.
*/

/*
--- Access Control Table ---
Visibility                        | private | <default> | protected | public
----------------------------------|---------|-----------|-----------|-------
1. Within the same class          |    ✓    |     ✓     |     ✓     |   ✓
2. From child class of same       |    X    |     ✓     |     ✓     |   ✓
   package                        |         |           |           |
3. From non-child class of        |    X    |     ✓     |     ✓     |   ✓
   same package                   |         |           |           |
4. From child class of outside    |    X    |     X     | ✓ (Note)  |   ✓
   package                        |         |           |           |
5. From non-child class of        |    X    |     X     |     X     |   ✓
   outside package                |         |           |           |
*(Note: (4) Only via child class reference)*
*/


// ==========================================
// Final Variables
// ==========================================

/*
-> In general, for instance & static variables it is not required to perform initialization explicitly. JVM will always provide default values.
-> But for the local variables JVM won't provide any default values. Compulsory we should perform initialization before using that variable.
*/


// --- 1. Final Instance Variables ---

/*
-> For the normal instance variable it is not required to perform initialization explicitly. JVM will provide default values.
-> If the instance variable declared as the final then compulsory we should perform initialization whether we are using or not, otherwise we will get Compile-time Error.
*/

// Ex:-
// class Test { int x; } // ✓
// class Test { final int x; } // X -> C.E.: variable x might not have been initialized

/*
Rules for final instance variables:
-> For the final instance variables we should perform initialization before constructor completion.
-> i.e., The following are various places for this:
   1) At the time of declaration
      Ex:-
      class Test {
          final int x = 10; // ✓
      }

   2) Inside instance block
      Ex:-
      class Test {
          final int x;
          {
              x = 10; // ✓ // instance block
          }
      }

   3) Inside constructor
      Ex:-
      class Test {
          final int x;
          Test() {
              x = 10;
          }
      }

-> Other than these if we are performing initialization anywhere else we will get Compile-time Error.
      Ex:-
      class Test {
          final int x;
          public void m1() {
              x = 10; // X -> C.E.: cannot assign a value to final variable x
          }
      }
*/


// --- 2. Final Static Variables ---

/*
-> For the normal static variables it is not required to perform initialization explicitly. JVM will always provide default values.
-> But for final static variables we should perform initialization explicitly. Otherwise we will get C.E.
*/

// Ex:-
// class Test { static int x; } // ✓
// class Test { final static int x; } // X -> C.E.: variable x might not have been initialized

/*
Rule:
-> For the final static variables we should perform initialization before class loading completion.
-> i.e., The following are various places to perform this:
   1) At the time of declaration
      Ex:-
      class Test {
          final static int x = 10; // ✓
      }

   2) Inside static block
      Ex:-
      class Test {
          final static int x;
          static {
              x = 10; // ✓ // static block
          }
      }

-> If we are performing initialization anywhere else we will get Compile-time Error.
      Ex:-
      class Test {
          final static int x;
          public void m1() {
              x = 10; // X -> C.E.: cannot assign a value to final variable x
          }
      }
*/


// --- 3. Final Local Variables ---

/*
-> For the local variables JVM won't provide any default values. Compulsory we should perform initialization before using that variable.

Ex 1:
class Test {
    public static void main(String[] args) {
        int x;
        System.out.println("Hello"); // ✓ (x is not used)
    }
}

Ex 2:
class Test {
    public static void main(String[] args) {
        int x;
        System.out.println(x); // X -> C.E.: variable x might not have been initialized
    }
}
*/

/*
-> Even though local variable declared as final it is not required to perform initialization if we are not using that variable.

Ex:-
class Test {
    public static void main(String[] args) {
        final int x;
        System.out.println("Hello Sai"); // ✓
    }
}
*/


// ==========================================
// Modifiers for Local Variables
// ==========================================

/*
-> The only applicable modifier for local variables is final. If we are using any other modifier we will get Compile-time Error.

Ex:-
class Test {
    public static void main(String[] args) {
        // public int a = 10;  // X
        // protected int b = 20; // X
        // private int c = 30; // X
        // static int d = 60;  // X
        final int x = 40;      // ✓
    }
}
*/

/*
-> Formal parameters of a method simply act as local variables of that method. Hence, a formal parameter can be declared as final.
-> If we declare a formal parameter as final within the method we can't change its value, otherwise we will get Compile-time Error.

Ex:-
class Test {
    public static void main(String[] args) {
        m1(10, 20);
    }
    public static void m1(final int x, int y) {
        // x = 20; // X -> C.E.: cannot assign a value to final parameter x
        y = 30;    // ✓
    }
}
*/

        // ==========================================
// Final Local Variables (Cont.)
// ==========================================

/*
m1(10, 20);
// - 10, 20 -> Actual parameters

public static void m1(final int x, int y) {
    // - x, y -> Formal parameters

    x = 1000; // X -> C.E.: Cannot assign a value to final variable x
    y = 2000; // ✓
    System.out.println(x + "---" + y);
}
*/


// ==========================================
// Static Modifier
// ==========================================

/*
-> Static -> Class level
-> Instance -> Object level

-> Static is the modifier applicable for variables & methods but not for classes (but inner class can be declared as static).
-> If the value of a variable is varied from object to object then we should go for instance variable. In the case of instance variable for every object a separate copy will be created.
-> If the value of a variable is same for all objects then we should go for static variable. In the case of static variable only one copy will be created at class level and share that copy for every object.

Ex:-
class Test {
    int x = 10;          // Instance variable (created when object is created)
    static int y = 20;   // Static variable (created at the beginning when class is loaded)

    public static void main(String[] args) {
        Test t1 = new Test();
        t1.x = 888;
        t1.y = 999;

        Test t2 = new Test();
        System.out.println(t2.x + "---" + t2.y); // 10 --- 999
        // For every object a separate copy will be created
    }
}
*/

/*
-> Static members can be accessed from both instance & static areas, whereas instance members can be accessed only from instance area directly. i.e., from static area we can't access instance members directly otherwise we will get Compile-time Error.
*/


// ==========================================
// Question on Declarations & Static/Instance Context
// ==========================================

/*
Q) Consider the following declarations:
   I.   int x = 10;
   II.  static int x = 10;
   III. public void m1() { System.out.println(x); }
   IV.  public static void m1() { System.out.println(x); }

-> Which of the above we can take simultaneously within the same class?
   A) I & III -> ✓
   B) I & IV  -> X (C.E.: non-static variable x cannot be referenced from a static context)
   C) II & III -> ✓
   D) II & IV  -> ✓
   E) I & II   -> X
   F) III & IV -> X
*/


// ==========================================
// Rules for Static Methods
// ==========================================

/*
-> For static methods compulsory implementation should be available whereas for abstract methods implementation should not be available. Hence abstract-static combination is illegal for methods.
-> For static methods overriding concept is applicable. Hence with in the same class we can declare 2 main methods with different arguments.

Ex:-
class Test {
    public static void main(String[] args) {
        System.out.println("String[]");
    }
    public static void main(int[] args) {
        System.out.println("int[]");
    }
}
// O/p: String[]
*/

/*
-> But JVM always call String arguments main method only. The other main method we have to call explicitly just like a normal method call.
-> Inheritance concept is applicable for static methods including main() method. Hence while executing child class if the child does not contain main method then the parent class main method will be executed.

Ex:-
class P {
    public static void main(String[] args) {
        System.out.println("Parent Class");
    }
}

class C extends P {
}

/*
Compilation:
javac P.java -> P.class
javac C.java -> C.class

Execution:
- java P -> Parent Class
- java C -> Parent Class (inherits main from P)
*/
        // ==========================================
// Native Modifier
// ==========================================

/*
-> Native is the modifier applicable only for methods but not for variables and classes.
-> The native methods are implemented in some other languages like C & C++, hence native methods also known as "foreign methods".
-> The main objectives of native keyword are:
   1) To improve performance of the system.
   2) To use already existing legacy non-Java code.

Pseudo Code / Structure to use native keyword:
*/
        class Native {
            static {
                // 1) Load native library
                System.loadLibrary("native library");
            }

            // 2) Declare a native method
            public native void m1();
        }

        class Child {
            public static void main(String[] args) {
                // 3) Invoke a native method
                Native n = new Native();
                n.m1();
            }
        }

/*
-> For native methods implementation is already available in other languages and we are not responsible to provide implementation. Hence native method declaration should compulsory ends with ';'.

Ex:-
class Test {
    // 1)
    public native void m1() {
        // X -> C.E.: native methods can't have a body
    }

    // 2)
    public native void m1(); // ✓
}
*/

/*
Important Points on Native:
1) For native methods implementation should be available in some other languages whereas for abstract methods implementation should not be available. Hence abstract-native combination is illegal combination for methods.
2) Native methods cannot be declared with strictfp modifier because there is no guarantee that old language follows IEEE 754 standard.
3) Hence abstract-native-strictfp combination is illegal for methods.
4) The main disadvantage of native keyword is it breaks platform independent nature of Java because we are depending on result of platform dependent languages.
*/
        // ==========================================
// Synchronized Modifier
// ==========================================

/*
-> Synchronized is the modifier applicable for methods & blocks. We can't declare class & variable with this keyword.
-> If a method (or) block declared as synchronized then at a time only one thread is allowed to operate on the given object.
-> The main advantage of synchronized keyword is we can resolve data inconsistency problems. But the main disadvantage of synchronized keyword is it increases waiting time of thread and affects performance of the system.
-> Hence, if there is no specific requirement it is never recommended to use synchronized keyword.
*/


// ==========================================
// Transient Modifier
// ==========================================

/*
-> Transient is the modifier applicable only for variables & we can't apply for methods & classes.
-> At the time of serialization, if we don't want to save the value of a particular variable to meet security constraints, then we should go for transient keyword.
-> At the time of serialization JVM ignores the original value of transient variable & default value will be serialized.
*/


// ==========================================
// Volatile Modifier
// ==========================================

/*
-> Volatile is the modifier applicable only for variables but not for methods & classes.
-> If the value of a variable keep on changing such type of variables we have to declare with volatile modifier.
-> If a variable declared as volatile then for every thread a separate local copy will be created.
-> Every intermediate modification performed by that thread will takes place in local copy instead of master copy.
-> Once the value got finalized just before terminating the thread the master copy value can be updated with local static value.
-> The main advantage of volatile keyword is we can achieve resolve data...
-> But the main disadvantage of volatile keyword is creating & maintaining a separate copy for every thread, increases complexity of the programming & affects performance of the system. Hence, if there is no specific requirement it is never recommended to use volatile keyword, & it is almost outdated keyword.
-> Volatile variable means it's value keep on changes whereas final variable means it's value never changes. Hence final-volatile combination is illegal combination for variables.
*/


// ==========================================
// Conclusion / Modifiers Summary
// ==========================================

/*
-> The only applicable modifier for local variables is final.
-> The modifiers which are applicable only for variables, but not for classes & methods are: Volatile & transient.
-> The modifiers which are applicable only for methods, but not for classes & variables are: Native & synchronized.
-> The modifiers which are applicable for top-level classes, methods & variables are public, <default>, final...
*/
    }
}
