public class Package {
    public static  void main(String[] args){
        // ===============Package Import Rules & Subpackages===========================

/*
Case 7:
-> Whenever we are importing a package, all classes & interfaces present in that package are available, but not subpackage classes.

Ex:-
java -> util (package) -> regex (subpackage) -> Pattern

-> To use Pattern class which of the following import is required?
   1) import java.*;          // X
   2) import java.util.*;     // X
   3) import java.util.regex.*; // ✓
   4) import java.util.regex.Pattern; // ✓
*/

/*
Case 8:
-> The following 2 packages are not required to import because all classes & interfaces present in these 2 packages are available by default to every Java program:
   1. java.lang package
   2. java.default package (Current working directory)
*/

/*
Case 9:
-> Import statement is totally compile-time issue. If no. of imports increases, the compile-time will be increased automatically, but there is no effect on execution time.
*/


// ==========================================
// Static Import
// ==========================================

/*
-> This concept introduced in 1.5 version.
-> According to SUN, Static import improves readability of the code. But according to worldwide programming experts (like us), static import reduces the readability of the code & creates confusion. It is not recommended to use static import.
-> Usually, we can access static members by using class names, but whenever we are using static import, it is not required to use class name and we can access static members directly.
*/

// --- Comparison Example ---

// Without Static Import:
        class TestWithoutStaticImport {
            public static void main(String[] args) {
                System.out.println(Math.sqrt(4));
                System.out.println(Math.random());
                System.out.println(Math.max(10, 20));
            }
        }

// With Static Import:
// import static java.lang.Math.sqrt;
// import static java.lang.Math.*;

        class TestWithStaticImport {
            public static void main(String[] args) {
                // System.out.println(sqrt(4));
                // System.out.println(random());
                // System.out.println(max(10, 20));
            }
        }


// ==========================================
// Explanation about System.out.println() & Static Import
// ==========================================

/*
class TestSysOut {
    static String name = "xyz";

    public static void main(String[] args) {
        TestSysOut.name.length();
        // - TestSysOut -> It is a class name
        // - TestSysOut.name -> Static variable present in Test class of type String
        // - length() -> It is a method present in String class
    }
}

class SystemExample {
    static java.io.PrintStream out;

    public static void main(String[] args) {
        System.out.println();
        // - System -> It is a class present in java.lang package
        // - System.out -> It is a static variable of type PrintStream present in System class
        // - println() -> It is a method present in PrintStream class
    }
}
*/

/*
-> out is a static variable present in System class, hence we can access by using class name.
-> But whenever we are using static import, it is not required to use class name and we can access out variable directly.

import static java.lang.System.out;

class TestDirectOut {
    public static void main(String[] args) {
        out.println("Hello");
    }
}
*/


// ==============Ambiguity in Static Import============================

/*
Ex:-
import static java.lang.Integer.*;
import static java.lang.Byte.*;

class TestAmbiguityStatic {
    public static void main(String[] args) {
        // System.out.println(MAX_VALUE); // C.E.: Reference to MAX_VALUE is ambiguous
    }
}

Note:
-> Two classes contain a variable or method with same name is very common. Hence ambiguity problem is also very common in static import.
*/

/*
-> While resolving static members compiler will give the precedence in the following order:
   1. Current class static members
   2. Explicit static import
   3. Implicit static import
*/

/*
Ex:-
import static java.lang.Integer.MAX_VALUE; // (2) Explicit static import
import static java.lang.Byte.*;            // (3) Implicit static import

class TestPrecedence {
    static int MAX_VALUE = 999;           // (1) Current class static member

    public static void main(String[] args) {
        System.out.println(MAX_VALUE);
    }
}

-> If we are commenting line (1), then explicit static import will get priority. Hence we will get Integer class MAX_VALUE i.e. output 2147483647.
-> If we are commenting lines (1) & (2), then Byte class MAX_VALUE will be considered & we will get 127 as o/p.
*/

/*
(-ve point):
-> Strictly speaking usage of class name to access static variables & methods improves readability of the code. Hence it is not recommended to use static import.
*/


// ==============Valid/Invalid Static Import Statement Questions============================

/*
Q) Which of the following import statements are valid?
   1) import java.lang.math.*;        // X (We should not use * after the class)
   2) import java.lang.math.sqrt.*;   // X (We should not use * after the method)
   3) import static java.lang.math;   // X
   4) import java.lang.math;          // ✓
   5) import static java.lang.math.*; // ✓
   6) import static java.lang.math.sqrt(); // X
   7) import static java.lang.math.sqrt;   // ✓
*/


// ==============Normal Import Vs Static Import============================

/*
-> We can use normal import to import classes & interfaces of a package. When ever we are using general import it is not required to use fully qualified name & we can use short names directly.
-> We can use static import to import static variables & methods of a class. When ever we are using static import then it is not required to class name to access static members we can access directly.
*/

/*
-> There are 9846 classes in Java according to 1.6v.

Package:
-> It is an encapsulation mechanism to group related classes and interfaces into a single module. The main purposes of packages are:
   1) To resolve naming conflicts.
   2) To provide security to the classes & interfaces so that outside person can't access directly.
   3) It improves modularity of the application.

-> There is one universally accepted convention to name packages i.e. to use internet domain name in reverse.

   com.icici.bank.housingloan.Account
   |___________| |________| |_____|
     domain name   module   class name
     in reverse    name /
                 sub-module
                    name

Ex:-
package com.durgajobs.itjobs;

public class HydJobs {
    public static void main(String[] args) {
        System.out.println("Getting jobs is very easy");
    }
}
*/


// ==========================================
// Compiling and Executing with Packages
// ==========================================

/*
1) javac HydJobs.java
   -> The generated class file will be placed in current working directory (CWD).
      CWD -> HydJobs.class

2) javac -d . HydJobs.java
   -d -> destination
   .  -> current working directory
   -> Generated class file will be placed into corresponding package structure.
      Structure: com -> durgajobs -> itjobs -> HydJobs.class

-> If the specified package structure is not already available then this command itself will create that package structure.
-> As the destination we can use any valid directory.

Ex:-
javac -d c: HydJobs.java
-> If c: is not already available then we will get Compile-time Error.
*/

/*
Running the class with package:
java com.durgajobs.itjobs.HydJobs
O/p: Getting Job is Very easy
*/


// ==========================================
// Conclusions & Rules for Packages
// ==========================================

/*
1) In any Java program there should be only at most 1 package statement. If we are taking more than one package statement we will get Compile-time Error.
   Ex:-
   // package pack1;
   // package pack2; // C.E.: class, interface, or enum expected
*/

/*
2) In any Java program the first non-comment statement should be package statement (if it is available).
   Ex:-
   // import java.util.*;
   // package pack1;
   // Class A { }
   // C.E.: class, interface, or enum expected
*/


// ==========================================
// Proper Structure of a Java Source File
// ==========================================

/*
-> The proper structure of a Java Source file is:

   Package Statement;              -> At most one
   Import Statements;              -> Any number
   class/interface/enum declarations -> Any number

   (Order is important)
*/

/*
-> The following are valid Java programs:
   1) [Empty File]           -> ✓ (An empty source file is a valid Java program.)
   2) [ package pack; ]      -> ✓
   3) [ import java.util.*;] -> ✓
   4) [ package pack; import java.util.*; ] -> ✓
   5) [ class A { } ]        -> ✓ (In this prog only creates .class file)
*/
    }
}
