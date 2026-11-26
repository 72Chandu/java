public class ch5 {
    public static  void main(String[] args){
/*
    Singleton classes :For any java class if we are allowed to create only one object, such type of class is called Singleton class.
    - Ex: Runtime, ActionServlet (Struts 1.x), Business Delegate (EJB), Service Locator (EJB) ... e.t.c.
    - The main advantage of Singleton is instead of creating a separate object for every requirement we can create a single object and reuse the same object for every requirement this approach improves memory utilization & performance of the system.
        Runtime r1 = Runtime.getRuntime();
        Runtime r2 = Runtime.getRuntime();
        Runtime r100 = Runtime.getRuntime();
    - Creation of our own Singleton Class :-
    - We can create our own Singleton classes also for this we have to use private constructor & factory method.
 */
        class Test {
            private static Test t;
            private Test() {}
            public static Test getInstance() {
                if (t == null) {
                    t = new Test();
                }
                return t;
            }
            public Object clone() {
                return this;
            }
        }

        Test t1 = Test.getInstance();
        Test t2 = Test.getInstance();
        Test t100 = Test.getInstance();
        Test t101 = t1.clone();

        //Factory method :By using class name if we call any method & return same class object then that method is considered as factory method
        Runtime r = Runtime.getRuntime(); // factory method
        DateFormat df = DateFormat.getInstance(); // factory method
        Test t = Test.getInstance(); // factory method

//        - Similarly we can create Doubleton, Tripleton ... xxx ton classes.
//        - How to create Doubleton class
        class Test {
            private static Test t1;
            private static Test t2;
            private Test() {
            }
            public static Test getInstance() {
                if (t1 == null) {
                    t1 = new Test();
                } else if (t2 == null) {
                    t2 = new Test();
                } else {
                    if (Math.random() < 0.5) {
                        return t1;
                    } else {
                        return t2;
                    }
                }
            }
        }
/*
    Rule :-
    Default Constructor :-
    - If we are not writing any constructor then compiler will always generate default constructor.
    - If we are writing atleast one constructor then compiler won't generate default constructor.
    - Hence a class can contain either programmer written constructor (or) compiler generated constructor, but not both simultaneously.
    Prototype of default Constructor :-
    1) It is always no argument Constructor.
    2) The access modifier of default constructor is same as class modifier but this rule is applicable public & <default>.
    3) It contains only one line, that is no argument call to super class constructor:
 */
        Test() {
            super();
        }

/*

        Programmers Code                 | Compiler Generated Code
        ---------------------------------|---------------------------------
                (1) class Test {                 | (1) class Test {
            //                           |         Test() {
        }                                |             super();
                                         |         }
                                         |     }
        ---------------------------------|---------------------------------
        (2) public class Test {          | (2) public class Test {
        //                               |         public Test() {
            }                            |             super();
                                         |         }
                                         |     }
        ---------------------------------|---------------------------------
        (3) class Test {                 | (3) class Test {
                void Test() {            |         Test() {
                    //                   |             super();
                }                        |         }
            }                            |         void Test() {
              // It is not a constructor |             //
               // It is a normal method  |         }
            }                            |     }
        ---------------------------------|---------------------------------
        (4) class Test {                 | (4) class Test {
                Test() {                 |         Test() {
                    //                   |             super();
                }                        |         }
            }                            |     }
        ---------------------------------|---------------------------------
        (5) class Test {                 | (5) class Test {
                Test() {                 |         Test() {
                    //                   |             this(10);
                }                        |         }
                Test(int i) {            |         Test(int i) {
                    //                   |             super();
                }                        |         }
            }                            |     }

--------------------------------------------------

        ## Page 237 (Notes 237)

        (6) class Test {                 | (6) class Test {
    Test(int i) {            |         Test(int i) {
        //                   |             super();
    }                        |         }
}                            |     }

Super & This :-
        - The first line inside a constructor should be either super() or this().
        - If we are not calling any thing compiler will always place super(.
Case (1):We have to keep either super() or this() only as the first line of the constructor.
 */
class Test {
    Test() {
        s.o.p("Hi");
        super(); // C.E.: Call to Super must be first statement in Constructor
    }
}

//Case (2):Within the constructor we can use either super() or this() but not both simultaneously

class Test {
    Test() {
        super(); // C.E.: Call to Super must be first statement in Constructor[cite: 47]
        this(); // C.E.
    }
}
//Case (3):We can use super & this only inside constructor if we are using any where else we can get compile time error.
    class Test {
    public void m1() {
        super(); // C.E.: Call to Super must be first statement in the constructor[cite: 48]
    }
}
/*
- summary table of differences / rules for super() vs this():
        - super() / this() are constructor calls.
  - must be used only in constructors, as the first statement only, and not both simultaneously.
        - this() : to call current class constructors.
        - super() : to call parent class constructors.
        - Compiler provides default super() but not this().
        - super() can be used to access parent class instance members.
        - super cannot be used inside static area.
 */
class Test {
      p.s.v.m() {
        s.o.println(Super.hashCode()); // X -> c.e.: Non-static variable Super can't be referenced from a Static Context[cite: 49]
    }
}

//Constructor overloading :A class can contain more than one constructor with same name but with different arguments & these constructors are considered as overloaded constructors.
class Test {
    Test(double d) {
        this(10);
        s.o.pln("double-args");
    }
    Test(int i) {
        this();
        s.o.pln("int-args");
    }
    Test() {
        s.o.pln("no-args");
    }
    public static void main(String[] args) {
        Test t1 = new Test(10.5); // No-args, int-args, double-args
        Test t2 = new Test(10); // No-args, int-args
        Test t3 = new Test(); // No-args
    }
}

/*- Inheritance & overriding concepts are not applicable for constructors.
- Every class in java including abstract class also can contain constructor. But interfaces can't have the constructors[cite: 50].
*/
Class Test {
Test() {} // √
  }
abstract Class Test {
Test() {} // √
  }
interface Test {
    Test() {} // X
}

//Case (1):Recursive method call is always Runtime Exception comes as successive constructor invocation is a Compile time error
class Test {
      p.s.v.m1() {
        m2();
    }
      p.s.v.m2() {
        m1();
    } // Runtime exception (StackOverflowError)
}
class Test {
    Test() {
        this(10);
    }
    Test(int i) {
        this();
    } // Compile time error
}

class P {
}
class C extends P {
} // √

class P {
    P() {}
}
class C extends P {
} // √

class P {
    P(int i) {}
}
class C extends P {
} // C.E.: Cannot find Symbol, Symbol: Constructor P(), location: class P
/*
Note :
   - If the parent class contains some constructors then while creating child class we have to take special care about constructors.
   - Whenever we are writing any argument constructor it is highly recommended to write no argument constructor also.
Case (3):If parent class constructor throws some checked exception compulsory child class constructor should throw some checked exception or its parent otherwise the code can't compile.
 */
class P {
    P() throws IOException {}
}
class C extends P {
} // C.E.: unreported Exception IOException
    }
}
