public class ch1 {
    public static void main(String[] args){
  /*
        Data Hiding:
        - Hiding of the data, so that outside person can't access our data directly.
        - By using private modifier we can implement Data Hiding.

        class Account {
            private double balance = 1000;
        }
        - The main advantage of Data Hiding is we can achieve Security.

        Abstraction:
        - Hiding internal implementation details & just highlighting the set of services what we are offering, is called "Abstraction".
        - Ex:
        - By Bank ATM machine, Bank people can highlight the set of services what they are offering without highlighting internal implementation. This concept is nothing but Abstraction[cite: 1].
        - By using interfaces & abstract classes, we can achieve abstraction[cite: 1].
        - The main advantages of Abstraction are[cite: 1]:
        1) We can achieve Security as no one is allowed to know our internal implementation.
        2) Without affecting outside person we can change our internal implementation. Hence Enhancement will become very easy.

        - The main disadvantage of Encapsulation is it increases the length of the code & slows down execution.

        Tightly Encapsulated class:
        - A Class is said to be tightly encapsulated iff every data member declared as private.
        - Whether the class contains getter & setter methods are not & whether those methods declared as public or not these are not required to check.
        */

        class A {
            private int balance;
            public int getBalance() {
                return balance;
            }
        }
      //Which of the following classes are Tightly Encapsulated:
        Class A{
            private int x = 10;
        }
        Class B extends A {
            int y = 20;
        }
        Class C extends A {
            private int z = 30;
        }

/*
    - It improves modularity of the application, meaning?

        Encapsulation:
        - Encapsulating data & corresponding methods (behaviour) into a single module is called "Encapsulation".
        - If any Java class follows Data hiding & Abstraction such type of class is said to be Encapsulated class.
        - Encapsulation = Data Hiding + Abstraction

 */
        class Account {
            private double balance;
            public double getBalance() {
                // validate user
                return balance;
            }
            public void setBalance(double balance) {
                // Validate user
                this.balance = balance;
            }
        }
        /*
        - Hiding data behind methods is the basic concept of Encapsulation.
        - The main advantages of encapsulation are we can achieve Security.
        - (1) Enhancement can become very easy.
        - (2) Improves modularity of the application.
 */

        //Ex 3: Which of the following classes are Tightly Encapsulated:
        Class A (by default what modifier to variables?){
            int x = 10;
        }
        Class B extends A (child of A){
            private int y = 20;
        }
        Class C extends A (child of A) {
            private int z = 30;
        }
       /* - Conclusion:
        - If parent class is not tightly Encapsulated then no child class is Tightly Encapsulated.

        IS-A Relationship:
        - It is also known as Inheritance.
        - By using extends keyword we can implement IS-A Relationship.
        - The main advantage of IS-A Relationship is Reusability of the Code.
        */
        class P {
            public void m1() {
            }
        }
        class C extends P {
            public void m2() {
            }
        }



        class Test {
            public static void main(String[] args) {
                // Case 1:
                P p = new P();
                p.m1(); // valid
                p.m2(); // X -> c.e.: Cannot find Symbol. Symbol: method m2(), location: class P

                // Case 2:
                C c = new C();
                c.m1(); // valid
                c.m2(); // valid

                // Case 3:
                P p = new C();
                p.m1(); // valid
                p.m2(); // X -> c.e.

                // Case 4:
                C c = new P(); // X -> c.e.: incompatible types found: P, required: C
            }
        }

/* Conclusion(s):
    1) What ever the parent class has by default available to the child - Hence with child class reference we can call both Parent & child class methods.
    2) What ever the child has by default not available to the parent - hence on the parent class reference we can call only parent class methods & we can't call child specific methods.
    3) Parent class reference can be used to hold child class objects by using that reference we can call only parent class methods but we can't call child specific methods.
    4) We can't use child class reference to hold parent class objects.
    Ex:
    - The common functionality which is required for any java classes is defined in Object class and by keeping that class as Super Class it's functionality by default available to every java classes.
    - Object -> Common functionality required for any Java Class (String, StringBuilder, Student, ...).
    - The common functionality which is required for all Exceptions & Errors is defined in Throwable class as Throwable is parent for all Exceptions & Errors, its functionality will be available automatically to every child not required to rewrite[cite: 7].
    - Q) Do Throwable has Object as parent class? -> yes
    - Java won't support for multiple inheritance but through interfaces it is possible.
     */
        class A extends B, C {
            // Not allowed
        }
        interface A extends B, C {
            // Allowed
        }

/*
    - Every class in Java is the child class of Object.
    - If our class doesn't extend any other class then only it is the direct child class of Object.
*/
        class A { }

//  - If our class extend any other class then our class is not directly child class of Object.
        class A extends B { }

//  - Cyclic inheritance is not allowed in Java.
        class A extends B {
        }
        class B extends A {
            // C.E.: Cyclic inheritance involving A
        }
        class A extends A {
            // C.E.
        }
/*  Has-A Relationship:
        - Has-A Relationship is also known as "Composition or Aggregation".
        - There is no specific keyword to implement Has-A Relationship though mostly we are using new keyword.
        - The main advantage of Has-A Relationship is Reusability (or Code Reusability).
 */
        class Car {
           Engine e = new Engine(); // Engine Specific functionality
        }
        class Engine {
        }
/* - The main disadvantage of Has-A Relationship is it increases dependency b/w the classes & creates maintenance problems.
    Composition Vs Aggregation:
        - In the case of Composition whenever Container object is destroyed, all Contained objects will be destroyed automatically
        i.e., without existing Container object there is no chance of existing Contained object i.e. Container & Contained object having strong association.

        - University is composed of several departments.
        - Whenever you are closing University automatically all departments will be closed. The relationship b/w University object &
          department object is strong association which is nothing but Composition.
    Aggregation:
        - Whenever Container object destroyed, there is no guarantee of destruction of Contained objects i.e., without existing
         Container object there may be a chance of existing Contained object i.e., Container object just maintains references of Contained objects. This relationship is called weak association which is nothing but Aggregation.
        - Several professors will work in the department.
        - Whenever we are closing the department still there may be a chance of existing professors. The relationship b/w department & professor is called weak association which is nothing but Aggregation.

*/

    // Overloading:
    public void m1(int i) {
        s.o.pln("int-arg");
    }
    public void m1(float f) {
        s.o.pln("float-arg");
    }
    public static void main(String[] args) {
        Test t = new Test();
        t.m1(); // no arg
        t.m1(10); // int-arg
        t.m1(10.5f); // float-arg
    }

/*- In overloading method resolution always takes care by compiler based on reference type, hence overloading is also considered as Compiletime polymorphism or Static polymorphism or Early Binding.
  - In Overloading Default-typecasting play very important role & Runtime object can be dummy.
*/
    }
}
