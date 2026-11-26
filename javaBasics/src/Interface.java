public class Interface {
    public static void main(String[] args){
        // ==========================================
// Interface
// ==========================================

/*
-> Any Service Requirement Specification (SRS) is considered as Interface.
-> From the client point of view, an interface defines the set of services what it is expecting.
-> From the service provider's point of view, an interface defines the set of services what it is offering.
-> Hence, an interface is considered as a contract b/w client & service provider.

Ex:-
-> By using Bank ATM GUI screen, Bank people will highlight the set of services what they are offering. At the same time the same screen describes the set of services what end-user is expected.
-> Hence, this GUI screen acts as a contract b/w the bank people & customer.
-> Within the interface we can't write any implementation, because it has to highlight just the set of services what we are offering or what you are expecting. Hence every method present inside interface should be abstract. Due to this, interface is considered as 100% pure abstract class.
*/


// ==========================================
// What is an Interface?
// ==========================================

/*
-> Any Service Requirement Specification (SRS) == Any contract b/w Client & Service provider == 100% pure abstract class is nothing but an interface.
-> The main advantages of interfaces:
   1) We can achieve security because we are not highlighting our internal implementation.
   2) Enhancement will become very easy, because without affecting outside person we can change our internal implementation.
   3) Two different systems can communicate via interface. (A Java application can talk with Mainframe system through interface).
*/


// ==========================================
// Declaration & Implementation of an Interface
// ==========================================

/*
-> We can declare an interface by using interface keyword, we can implement an interface by using implements keyword.

Ex:-
interface Interf {
    void m1(); // by default public abstract void m1();
    void m2();
}

abstract class ServiceProvider implements Interf {
    public void m1() {
        // implementation
    }
}

-> If a class implements an interface compulsory we should provide implementation for every method of that interface otherwise we have to declare class as abstract. Violation leads to Compile-time Error.
-> Whenever we are implementing an interface method compulsory it should be declared as public otherwise we will get Compile-time Error.
*/


// ==========================================
// Extends Vs Implements
// ==========================================

/*
1. A class can extend only one class at a time.
2. A class can implement any no. of interfaces at a time.
3. A class can extend a class and can implement any no. of interfaces simultaneously.
4. An interface can extend any no. of interfaces at a time.

Ex:-
interface A {}
interface B {}
interface C extends A, B {
}
*/

/*
Q) Which of the following is True?
   1) A class can extend any no. of classes at a time. -> X
   2) A class can implement only one interface at a time. -> X
   3) A class can extend a class and can implement an interface, but not both simultaneously. -> X
   4) An interface can extend only one interface at a time. -> X
   5) An interface can implement any no. of classes at a time. -> X
   6) None of the above -> ✓
*/

/*
Q) Consider the expression: X extends Y. For which of the following possibilities this expression is true?
   1) Both should be classes
   2) Both should be interfaces
   3) Both can be either classes or interfaces -> ✓
   4) No restriction
*/

/*
Ex:-
1) X extends y, z           -> X, Y, Z should be interfaces
2) X extends y implements z -> X, Y -> classes, Z -> interface
3) X implements y extends z -> C.E. (implements must come after extends)
*/


// ==========================================
// Interface Methods
// ==========================================

/*
-> Whether we are declaring or not, every interface method is by-default public & abstract.

Ex:-
interface Interf {
    void m1();
}

-> public: To make this method available for every implementation class.
-> abstract: Because interface methods specifies requirements but not implementation.
-> Hence the following method declarations are equal inside interface:
   1) void m1();               -> ✓
   2) public void m1();        -> ✓
   3) abstract void m1();      -> ✓
   4) public abstract void m1(); -> ✓
*/

/*
-> As every interface method is by-default public & abstract the following modifiers are not applicable for interface methods:
   - private
   - protected
   - <default>
   - final
   - static
   - strictfp
   - synchronized
   - native
   (All of these are invalid / X)
*/

/*
Q) Which of the following method declarations are valid inside interface?
   1) public void m1() {}          -> X (has body)
   2) public static void m1();     -> X
   3) public synchronized void m1(); -> X
   4) private abstract void m1();  -> X
   5) public abstract void m1();   -> ✓
*/


// ==========================================
// Interface Variables
// ==========================================

/*
-> An interface can contain variables, the main purpose of those variable is to specify constants at requirement level.
-> Every interface variable is always public, static, final whether we are declaring or not.

Ex:-
interface Interf {
    int x = 10;
}

-> public: To make this variable available for every implementation class.
-> static: Without existing object also implementation class can access this variable.
-> final: Implementation class can access this variable but can't modify.

-> Hence inside interface the following declarations are valid & equal:
   1) int x = 10;
   2) public int x = 10;
   3) public static int x = 10;
   4) public static final int x = 10;
   5) static final int x = 10;
   6) final int x = 10;
   7) static int x = 10;
*/

/*
-> As interface variables are public, static & final we can't declare with the following modifiers:
   - private
   - protected
   - <default>
   - transient
   - volatile
   (Invalid / X)

-> For the interface variable compulsory we should perform initialization at the time of declaration only otherwise we will get Compile-time Error.

Ex:-
interface Interf {
    int x; // X -> C.E.: = expected
}
*/

/*
Q) Which of the following variable declarations are allowed inside interface?
   1) int x = 10;                  -> ✓
   2) val x;                       -> X
   3) private int x = 10;          -> X
   4) public int x = 10;           -> ✓
   5) transient int x = 10;        -> X
   6) volatile int x = 10;         -> X
   7) public static final int x = 10; -> ✓
*/
        // ==========================================
// Interface Variables Modification & Naming Conflicts
// ==========================================

/*
-> Inside implementation classes we can access interface variables, but we can't modify these values.

Ex:-
interface Interf {
    int x = 10;
}

class Test implements Interf {
    public static void main(String[] args) {
        // x = 888; // X -> C.E.: cannot assign a value to final variable x
        System.out.println(x); // 10
    }
}
*/


// ==========================================
// Interface Naming Conflicts
// ==========================================

/*
1) Method Naming Conflicts:

Case 1: If two interfaces contain a method with same signature & same return type, in the implementation class we can provide implementation for only one method.

Ex:-
interface Left {
    public void m1();
}

interface Right {
    public void m1();
}

class Test implements Left, Right {
    public void m1() {
        // ...
    }
} // ✓
*/

/*
Case 2: If two interfaces contains a method with same name but different args then, in the implementation class we have to provide implementation for both methods & these methods are considered as overloaded methods.

Ex:-
interface Left {
    public void m1();
}

interface Right {
    public void m1(int i);
}

class Test implements Left, Right {
    public void m1() {
        // implementation for Left
    }
    public void m1(int i) {
        // implementation for Right (overloaded methods)
    }
}
*/

/*
Case 3: If two interfaces contains a method with same signature but different return types, then it is impossible to implement both interface at a time.

Ex:-
interface Left {
    public void m1();
}

interface Right {
    public int m1();
}

// class Test implements Left, Right { } // X -> C.E.
-> We can't create any Java class which implements both interfaces simultaneously.

Q) Is it possible a Java class can implement any no. of interfaces simultaneously?
*) Yes, except if two interfaces contain a method with same signature but different return types.
*/


// ==========================================
// Variable Naming Conflicts in Interfaces
// ==========================================

/*
Ex:-
interface Left {
    int x = 888;
}

interface Right {
    int x = 999;
}

class Test implements Left, Right {
    public static void main(String[] args) {
        // System.out.println(x); // C.E.: reference to x is ambiguous
    }
}

-> There may be a chance of 2 interfaces contains a variable with same name & may raise variable naming conflicts. But we can resolve these naming conflicts by using interface name.
   System.out.println(Left.x);  // 888
   System.out.println(Right.x); // 999
*/


// ==========================================
// Marker Interface
// ==========================================

/*
-> If an interface wont contain any method & by implementing that interface if our object will get ability such type of interfaces are called marker interface (or) tag interface (or) ability interface.

Ex:- Serializable, Cloneable, RandomAccess, SingleThreadModel...
-> These interfaces are marked for some ability.
-> By implementing Serializable interface we can send object across the network and we can save state of object to a file. This extra ability is provided through Serializable interface.
-> By implementing Cloneable interface our object will be in a position to provide exactly duplicate object.

Q) Marker interface wont contain any method then how the objects will get that special ability?
-> JVM is responsible to provide required ability in marker interfaces.
Q) Why JVM is providing required ability in marker interface?
-> To reduce complexity of the programming.
Q) Is it possible to create our own marker interface?
-> Yes. But customization of JVM is required.
Ex:- Sleepable, Eatable, Jumpable, Lovable, Runnable...
*/


// ==========================================
// Adapter Class
// ==========================================

/*
-> Adapter class is a simple java class that implements an interface, an interface only with empty implementation.

Ex:-
interface X {
    void m1();
    void m2();
    // ...
    void m1000();
}

abstract class AdapterX implements X {
    public void m1() {}
    public void m2() {}
    // ...
    public void m1000() {}
}

-> If we create an object for this empty result so for this class are declare as abstract by default abstract.
-> If we implement an interface directly we compulsory we should provide implementation for every method of that interface, whether we are interested or not & whether it is required or not. It increases length of the code, so that readability will be reduced.
-> If we extend adapter class instead of implementation interface directly then we have to provide implementation of only for required method but not all. This approach reduce length of the code & improve readability.

Ex:-
class Test extends AdapterX {
    public void m1() {
        // required implementation only
    }
}
*/


// ==========================================
// Concrete Class Vs Abstract Class Vs Interface
// ==========================================

/*
1. We don't know anything about implementation just we have requirements specification, then we should go for interface.
   Ex: Servlet.
2. We are talking about implementation but not completely (just partially implementation) then we should go for abstract class.
   Ex: GenericServlet, HttpServlet.
3. We are talking about implementation completely & ready to provide service then we should go for concrete class.
*/
        // ==========================================
// Concrete Class Vs Abstract Class (Cont.)
// ==========================================

/*
-> We are talking about implementation completely & ready to provide service. Then we should go for concrete class.
-> Ex:- Our own Servlet.
*/


// ==========================================
// Difference b/w Interfaces & Abstract Class
// ==========================================

/*
---------------------------------------------------------------------------------------------------------
| Interface                                     | Abstract Class                                        |
---------------------------------------------------------------------------------------------------------
| 1) If we don't know any thing about           | 1) If we are talking about implementation but not     |
|    implementation just we have requirement    |    completely (partially implementation) then we      |
|    specification, then we should go for       |    should go for abstract class.                      |
|    interface.                                 |                                                       |
---------------------------------------------------------------------------------------------------------
| 2) Every method present inside interface is   | 2) Every method present inside abstract class need    |
|    by default public & abstract.              |    not be public & abstract, we can take concrete     |
|    |                                          |    methods also.                                      |
---------------------------------------------------------------------------------------------------------
| 3) The following modifiers are not allowed    | 3) There are no restrictions for abstract class       |
|    for interface methods:                     |    method modifiers, i.e., we can use any modifier.   |
|    strictfp, protected, static, native,       |                                                       |
|    private, final, synchronized               |                                                       |
---------------------------------------------------------------------------------------------------------
| 4) Every variable present inside interface    | 4) Abstract class variables need not be public,       |
|    is public, static, final, by default       |    final, static.                                     |
|    whether we are declare as not.             |                                                       |
---------------------------------------------------------------------------------------------------------
| 5) For the interface variables we can't       | 5) There are no restriction for abstract class        |
|    declare the following modifiers:           |    variable modifiers.                                |
|    private, protected, transient, volatile    |                                                       |
---------------------------------------------------------------------------------------------------------
| 6) For the interface variables compulsory     | 6) For the abstract class variables there is no       |
|    we should perform initialization at the    |    restriction like performing initialization at      |
|    time of declaration only.                  |    the time of declaration.                           |
---------------------------------------------------------------------------------------------------------
| 7) Inside interface we can't take instance    | 7) Inside abstract class we can take static block     |
|    & static blocks.                           |    & instance blocks.                                 |
---------------------------------------------------------------------------------------------------------
| 8) Inside interface we can't take            | 8) Inside abstract class we can take constructor.     |
|    constructor.                               |                                                       |
---------------------------------------------------------------------------------------------------------
*/


// ==========================================
// Q&A on Abstract Classes & Interfaces
// ==========================================

/*
Q) Inside abstract class we can take constructor, but we can't create an object of abstract class. What is the need?
-> Abstract class constructor will be executed whenever we are create child class object to perform initialization of parent class instance variable at parent level only and this constructor meant for child object creation only.
*/

/*
Q) Inside interface every method should be abstract where as in abstract class also we can take only abstract methods then what is the need of interface?
A) -> Interface purpose we can replace abstract class, but it is not a good programming practice as we are missing the role of abstract class.
   -> We should bring abstract class into the picture whenever we are talking about implementation.
*/
    }
}
