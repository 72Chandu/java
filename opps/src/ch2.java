public class ch2 {

/*
  - Any version immediately, first it promotes that assignment to the next level and checks for matched method.
  - If the matched method is available then it will be considered and if it is not available then compiler once again promotes this assignment to the next level.
  - This process will be continued until all possible promotions. After completing all promotions still if the matched method is not available then only we can get C.E.
  - This fact is called Automatic promotion in overloading.
  - The following are various possible promotions in Overloading:
    byte -> short -> int -> long -> float -> double
    char -> int
*/
Class Test {
   public void m1(int i) {
       s.o.pln("int-arg");
   }
   public void m1(float f) {
       s.o.pln("float-arg");
   }
}
t.m1('a'); // int-arg
t.m1(10l); // float-arg
t.m1(10.5); // X C.E.: Cannot find Symbol. Symbol: method m1(double), location: Class Test


/* Method Signature :-
   - Method Signature consists of name of the method & argument list.
   - Ex.: public void m1(int i, float f) -> m1(int, float) is the method signature.
   - In Java return type is not part of method signature.
   - Compile will always use method signature while resolving method calls.
   - Within the same class two methods with the same signature not allowed otherwise we can get Compiletime Error.
 */
    Class Test {
        public void m1(int i) {
        }
        public int m1(int i) {
            return 10;
        }
    }
    // C.E.: m1(int) has already defined in Test

/*Overloading :-
   - Two methods are said to be overloaded iff method names are same but arguments are different.
   - Lack of overloading in 'C' increases complexity of the program. In C language if there is a change in method argument type compulsory we should go for new method name.
   - Ex: abs() -> int, labs() -> long, fabs() -> float, ...
   - But in Java two methods having the same name with different arguments is allowed & these methods are considered as Overloaded methods.
   - Ex: abs(int), abs(long), abs(float)
   - Having overloading concept in Java simplifies the programming.
 */
    Class Test {
        public void m1() {
            s.o.pln("no-arg");
        }
    }
// case 1 - In Overloading more specific version will get higher priority.
    Class Test {
        public void m1(StringBuffer sb) {
            s.o.pln("StringBuffer-arg");
        }
        public void m1(String s) {
            s.o.pln("String-version");
        }
        public static void main(String[] args) {
            Test t = new Test();
            t.m1(new StringBuffer("durga")); // StringBuffer-args
            t.m1("durga"); // String version
            t.m1(null); // String version
        }
    }

//- Case 2:In overloading method resolution child-argument will get more priority than parent argument.

    Class Test {
        public void m1(Object o) {
            s.o.pln("Object version");
        }
        public void m1(String s) {
            s.o.pln("String Version");
        }
        public static void main(String[] args) {
            Test t = new Test();
            t.m1(new Object()); // Object version
            t.m1("durga"); // String version
            t.m1(null); // String version
        }
    }
/*
- Hence overriding is also known as "runtime polymorphism or dynamic polymorphism or late binding".
- Overriding method resolution is also known as "Dynamic method dispatch".
- Rules for overriding :-
1) In overriding method name & arguments must be matched i.e., method signatures must be matched.
2) In overriding return type must be matched, but this rule is applicable until 1.4 version. From 1.5 version onwards co-variant
return types are allowed. According to this child method return type need not be same as parent method return type. Its child classes also allowed.
 */
    Class P {
        public Object m() {return null;}
    }
    Class C extends P {
        public String m() {return null;}
    }
/*
- Co-variant return type concept is applicable only for object type but not for primitive types.
- (3) We can't override parent class final method. But we can use it as is[cite: 18].
- (4) Private methods are not visible in child classes hence overriding concept is not applicable for private methods.
- (5) Based on our requirement we can declare the same parent class private method in child class also it is valid but it is not overriding.
 */
    Class P {
        private void m1() {}
    }
    Class C extends P {
        private void m1() {} // Compiles fine, but not overriding.
    }
/*
- For parent class abstract methods we should override in child class to provide implementation.
- We can override parent class non-abstract method as abstract in child class to stop parent class method implementation availability to the child classes.
- We can override non-abstract method. The main advantage is we can stop the availability of parent method implementation on next level child class.
*/
    Class P {
        public void p() {}
    }
    abstract Class C extends P {
        public abstract void p();
    }
    /*
- The following modifiers won't play any restrictions in overriding:
  - native
  - synchronized
  - strictfp
- While overriding we can't decrease scope of the modifier, but we can increase. The following are various acceptable overriding: - Public -> Public
  - Protected -> Protected / Public
  - Default -> Default / Protected / Public
  - Private -> Private method can't be override
*/
    Class P {
        public void m() {}
    }
    Class C extends P {
        protected void m() {} // C.E.: m() in C cannot override m() in P (attempting to assign weaker access privileges; was public)
    }
/*
   - This rule is applicable while implementing interface methods also.
   - Whenever we are implementing any interface method compulsory it should be declared as public because every interface method is public by default[cite: 20].
*/
    interface Interf {
        void m1();
    }
    Class Test implements Interf {
        void m1() {} // C.E.: attempt to assign weaker access privileges; was public
    }
/*
    - (2) If child class method throws some checked exception then compulsory parent class method should throw the same checked exception or its class exception. Parent otherwise we will get C.E.
    - But there is no rule for unchecked exception.
 */
    Class P {
        public void m() {}
    }
    Class C extends P {
        public void m() throws Exception {} // C.E.: m() in C cannot override m() in P; overridden method does not throw Exception
    }
}