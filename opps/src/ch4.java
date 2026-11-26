public class ch4 {

    //Static Control Flow in parent & Child classes :-

    class Base {
        static int x = 10;
        static {
            m1();
            s.o.pln("Base SB");
        }
        public static void main(String[] args) {
            m1();
            s.o.pln("Base main");
        }
        public static void m1() {
            s.o.pln(y);
        }
        static int y = 20;
    }
    class Derived extends Base {
        static int x = 100;
        static {
            m1();
            s.o.pln("DFSB");
        }
        public static void main(String[] args) {
            m1();
            s.o.pln("Derived main");
        }
        public static void m1() {
            s.o.pln(y);
        }
        static int y = 200;
    }
/*
- Process:
- java Derived
- `Base.class`, `Derived.class`
- java Derived
    1) Identification of static members from parent to child (1 to 11)
            2) Execution of static variable assignments & static blocks from parent to child (1 to 22)
            3) Execution of only child class main method (23 to 26) (because main method in parent class is overriding in child class, the child class main method is executed)

Process :Whenever we are trying to load child class then automatically parent class will be loaded to make parent class members available to the child class. Hence whenever we are executing child class the following is the flow with respect to static members step:
       1) Identification of static members from parent to child.
       2) Execution of static variable assignments & static blocks from parent to child.
       3) Execution of only child class main method [If the child class won't contain main method then automatically parent class main() method will be executed].
       Note:Whenever we are loading child class automatically parent class will be loaded. But whenever we are loading parent class child class won't be loaded.
 */

    class Parent {
        int x = 10;
        {
            m1();
            s.o.pln("P IIB");
        }
        Parent() {
            s.o.pln("Constructor");
        }
        public static void main(String[] args) {
            Parent p = new Parent();
            s.o.pln("main");
        }
        public void m1() {
            s.o.pln(y);
        }
        int y = 20;
    }

/*
Process :Whenever we are creating an object the following sequence of events will be performed automatically:
     1) Identification of instance member from top to bottom (1 to 8).
     2) Execution of instance variable assignments & instance blocks from top to bottom (9 to 14).
     3) Execution of Constructor (15).
     Note :Static control flow is only one time activity and it can be performed at the time of class loading. But Instance control flow is not one time activity for every object creation it will be executed.
     Instance Control flow from parent to child :-
 */
    class Parent {
        int x = 10;
        {
            m1();
            s.o.pln("parent");
        }
        Parent() {
            s.o.pln("parent Constructor");
        }
    }


    public static void main(String[] args) {
        Parent p = new Parent();
        s.o.pln("child main");
    }
    public void m1() {
        s.o.pln(y);
    }
    int y = 20;
}
class Child extends Parent {
    int x = 100;
    {
        m2();
        s.o.pln("C IIB");
    }
    Child() {
        s.o.pln("Child Constructor");
    }
    public static void main(String[] args) {
        Child c = new Child();
        s.o.pln("child main");
    }
    public void m2() {
        s.o.pln(j);
    }
    int j = 200;
}

/*
Process :-
        - Whenever we are creating child class object the following sequence of execute events will be performed automatically[cite: 38]:
        1) Identification of instance member from parent to child.
        2) Execution of instance variable assignments & instance blocks only in parent class
        3) Execution of parent class Constructor.
        4) Execution of instance variable assignments & instance blocks only in child class.
        5) Execution of child class Constructor.

Constructors :-
      - Object creation is not enough compulsory we should perform initialization then only that object is in a position to provide response properly.
      - Whenever we are creating an object some piece of the code will be executed automatically to perform initialization this piece of code is nothing but Constructor. Hence, the main objective of Constructor is to perform initialization for the newly created Object.
 */
class Student {
    int rollno;
    String name;
    Student(String name, int rollno) {
        this.name = name;
        this.rollno = rollno;
    }
    public static void main(String[] args) {
        Student s1 = new Student("durga", 101);
        Student s2 = new Student("ravi", 102);
    }
}

/*
Instance block Vs Constructor :-
      - At the time of object creation if we want to perform initialization of instance variable then we should go for Constructor.
      - Other than initialization activity if we want to perform any activity at the time of Object creation then we should go for instance block.
      - We can't replace Constructor with instance block because Constructor can take argument where as instance block can't take arguments.
      - Similarly we can't replace instance block with Constructor because a class can contain more than one Constructor. If we want to replace
        instance block with Constructor then in every Constructor we have to write instance block code because at runtime which Constructor will be called we can't expect C.E results duplicate & creates maintenance problems.
 */
class Test {
    static int count = 0;
    Test() {
        count++;
    }
    Test(int i) {
        count++;
    }
    public static void main(String[] args) {
        Test t1 = new Test();
        Test t2 = new Test(10);
    }
}

/*
Rules to define Constructors :-
1) The name of the class & name of the Constructor must be matched.
2) Return type concept is not applicable for Constructor even `void` also. By mistake if we declare return type for the Constructor
we won't get any Compile-time (or) Runtime errors, because compiler treats it as method.
 */
class Test {
    void Test() { // It is a normal method but not Constructor
    }
}
/*It is legal (for stupid) to have a method whose name is exactly same as class name.
3) The only applicable modifiers for Constructors are `public`, `private`, `protected`, `<default>` (APPD). If we are trying to use
any other modifier we will get Compile-time Error saying modifier `xxx` is not allowed here (Static / final / strictfp ...).
 */
class Test {
    private Test() {
    }
}
}
