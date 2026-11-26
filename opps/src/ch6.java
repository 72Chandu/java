public class ch6 {
    public static void main(String[] args){

        class P {
            P() throws IOException {
            }
        }
        class C extends P {
            C() throws IOException / Exception {
            }
        }
        /*
        - Q) Which of the following is True?
        - (1) Every class contains Constructor [✓]
        - (2) Only concrete classes can contain constructors but not abstract classes [X]
        - (3) The name of the constructor need not be same as class name [X]
        - (4) Return type is applicable for the constructor [X]
        - (5) The only applicable modifiers for constructors are public & default [X]
        - (6) If we are trying to declare return type for the constructor we will get Compiletime Error [X]
                - (7) Compiler will always generate default constructor [X]
                - (8) The access modifier of the default constructor is always default [X]
        - (9) The first line inside every constructor should be super() [X]
                - (10) The first line [...] should be super() or this() [✓]

        - (13) Interface can contain Constructor [X]
        - (14) Both overloading & overriding concepts are applicable for constructor [X]
        - (15) Overloading concept is applicable for constructor [✓]

        Type-Casting :Parent class reference can be used to hold child class object.
        - Ex: Parent p = new Child();
        - Similarly, interface reference can be used to hold implemented class object.
        - Ex: Runnable r = new Thread();
        - Syntax:
        A b = (C) d;
        (Class/interface name) (Reference variable) = (Class/interface name) (Object reference/object name)
        - Compile-time check (1) :-
         - C & type of d must have some relationship (either parent to child or child to parent or same type). Otherwise we will get compile-time error saying "Incompatible types - found type required type".
         */
        Object o = new String("durga");
        StringBuffer sb = (StringBuffer) o;
        String s = new String("durga");
        SB sb = (SB) s; // X
        // C.E.: incompatible types, found: java.lang.String, required: java.lang.SB
        //Compile-checking rules :C must be either same or derived type of A otherwise we will get compile-time error saying "incompatible types, found: C, required: A".
        Object o = new String("durga");
        String s = (String) o; // ✓
        String s = new String("durga");
        StringBuffer sb = (StringBuffer) o; // X
        // C.E.: incompatible types, found: Object, required: SB

        //Runtime checking Rule 3 :The underlying object type of 'd' must be either same or derived type of 'C', otherwise we will get runtime exception saying "ClassCastException".
        Object o = new String("durga");
        SB sb = (SB) o; // X -> R.E.: CCE
        Object o = new String("durga");
        String s = (String) o; // ✓
        Base b = new Derived();
        Object o = (Base3) b;
        Object o = (Base1) b;
        Base1 b1 = (Base2) b; // C.E.: Incompatible types, found: Base2, required: Base1

        //Strictly speaking in type-casting just we are converting only type of object but not underlying object itself.
        String s1 = new String("durga");
        Object o = (Object) s1;
        s.o.p(s1 == o); // true
        class A {
            public void m1() {
                s.o.p("A");
            }
        }
        class B extends A {
            public void m1() {
                s.o.p("B");
            }
        }
        class C extends A {
            public void m1() {
                s.o.p("C");
            }
        }
        C c = new C();
        c.m1(); // C
        ((B) c).m1(); // B (It is type but internally at runtime it is C type)
        ((A) c).m1(); // A (It is A type but internally at runtime it is C type)

        class A {
            public static void m1() {
                s.o.p("A");
            }
        }
        class B extends A {
            public static void m1() {
                s.o.p("B");
            }
        }
        class C extends A {
            public static void m1() {
                s.o.p("C");
            }
        }
        C c = new C();
        c.m1(); // C
        ((B) c).m1(); // B
        ((A) c).m1(); // A


        class A {
            int x = 777;
        }
        class B extends A {
            int x = 888;
        }
        class C extends A {
            int x = 999;
        }
        C c = new C();
        s.o.p(c.x); // 999
        s.o.p(((B) c).x); // 888
        s.o.p(((A) c).x); // 777

/*
        - If we declare all variables as Static then there is no change of the o/p.
        - Whether the variable is Static or instance variable resolution should be done based on reference type but not based on runtime object
        Coupling :The degree of dependency b/w the components is called "Coupling".
*/
        class A {
            static int i = B.j;
        }
        class B {
            static int j = C.m1();
        }
        class C {
            public static int m1() {
                return D.k;
            }
        }
        class D {
            static int k = 10;
        }
        /*The above components are said to be Highly Coupled with each other. Tightly Coupling is not recommended because it has several serious disadvantages.
        - Hence, enhancement can become difficult.
        - It reduces maintainability.
        - It doesn't promote reusability.
        - Hence it is highly recommended to maintain Loosely Coupling & dependency b/w the components should be as less as possible.
          Cohesion :For every component a clear well-defined functionality we have to define, such type of component is said to follow High-Cohesion.
        - Login page, validation page, Error page, inbox page, compose-page -> TotalServlet (Low-Cohesion)
        - Login-page -> LoginServlet, validation-page -> ValidServlet, ... (High-Cohesion)
        - High-Cohesion is always a good programming practice which has several advantages.
        - (1) Without affecting remaining components we can modify any component hence enhancement will become very easy.
        - (2) It improves maintainability of the application.
        - (3) It promotes reusability of the code.
        - Whenever validation is required we can use the same validate servlet without rewriting.
        - Note:Loosely coupling & high-cohesion are good programming practices.
         */
    }
}
