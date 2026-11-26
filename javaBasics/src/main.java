public class main {
    public static void main(String[] args){

/*
-> Whether the class contains main() or not & whether the main() is properly declared or not, these checkings are not responsibilities of compiler. At runtime, JVM is responsible for these checkings.
-> If the JVM unable to find required main() then we will get Runtime Exception saying "NoSuchMethodError: main".

Ex!:
Class Test {
}
Compile: javac Test.java  -> ✓
Run: java Test        -> R.E.! NoSuchMethodError: main

-> JVM always searches for the main() with the following signature:
   public static void main(String[] args)

   - public: To call by JVM from anywhere
   - static: Without existing Object also JVM [can execute it]
   - void: [return type]
   - main: Name of method
   - String[] args: Command-line arguments

-> If we are performing any change to the above signature we will get Runtime Exception saying "NoSuchMethodError: main".
-> Anywhere the following changes are acceptable:
   1) We can change the order of modifiers. i.e. instead of public static we can take static public.
   2) We can declare String[] in any valid form:
      String[] args  -> ✓
      String args[]  -> ✓
      String... args -> ✓
   3) Instead of args we can take any valid Java identifier.
   4) Instead of String[] we can take var-arg String parameter i.e. String...
      main(String[] args) => main(String... args) -> ✓
   5) main() can be declared with the following modifiers also:
      (i) final
      (ii) synchronized
      (iii) strictfp
*/

// Ex:-
        class TestValidMain {
            final static synchronized strictfp public void main(String... args) {
                System.out.println("Hai durga");
            }
        }

/*
Q) Which of the following main() declarations are valid?
   (i) public static int main(String[] args)           -> X
   (ii) static public void Main(String[] args)         -> X
   (iii) public synchronized strictfp final void main(String[] args) -> X
   (iv) public final static void main(String[] args)   -> X
   (v) public strictfp synchronized static void main(String[] args) -> ✓

Q) In which of the above cases we will get Compile-time Error?[cite: 59]
   Ans:- No where, All Cases will Compile[cite: 59]. (Note: They compile successfully, but fail at runtime with NoSuchMethodError if signature doesn't match JVM's strict expectations like incorrect return type or method name casing).
*/


// ==========================================
// Inheritance & Overloading with main()
// ==========================================

/*
-> Inheritance concept is applicable for static methods including main() also. Hence if the child class doesn't contain main() then parent class main() will be executed while executing child class[cite: 59].
*/

        class P {
            public static void main(String[] args) {
                System.out.println("I.U. durga s/w");[cite: 59]
            }
        }

        class C extends P {
        }

/*
javac p.java -> ✓[cite: 59]
java p       -> o/p: I.U durga s/w[cite: 59]
java c       -> o/p: I.U durga s/w[cite: 59]
*/

// Ex2:-
        class P2 {
            public static void main(String[] args) {
                System.out.println("I love");[cite: 60]
            }
        }

        class C2 extends P2 {
            public static void main(String[] args) {
                System.out.println("dugasiw");[cite: 60]
            }
        }

/*
javac p.java -> ✓[cite: 60]
java p       -> o/p: I love
java c       -> o/p: dugasiw
-> It seems to be overriding concept is applicable for static methods, but it's not overriding but it is method hiding[cite: 60].
-> Overloading concept is applicable for main() but JVM always calls String[] argument method only. The other method we have to call explicitly[cite: 60].
*/

        class TestOverloadMain {
            public static void main(String[] args) {
                System.out.println("dugasiw");[cite: 60]
            }

            public static void main(int[] args) {
                System.out.println("re good");[cite: 60]
            }
        }



// Customizing Main Method

/*
Q) Instead of main is it possible to configure any other method as main method?
-> Yes, but inside JVM we have to configure some changes then it is possible.
*/

// Explanation about System.out.println()
/*
class Test {
    static String name = "durga";
}
Test.name.length();
- Test          -> It is a class name
- Test.name     -> It is a static variable of type String present in Test class
- length()      -> It is a method present in String class

System.out.println();
- System        -> It is a Class Name present in java.lang
- System.out    -> Static variable of type PrintStream present in System class
- println()     -> It is a method present in PrintStream class
*/
    }
}
