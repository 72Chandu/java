public class operator {
    public static void main(String[] args){

/*
-> Increment:
   - Pre-increment  -> int x = ++y;
   - Post-increment -> int x = y++;

-> Decrement:
   - Pre-decrement  -> int x = --y;
   - Post-decrement -> int x = y--;

Expression Table (Initial value of x = 4, y = 5 / context):
Expression | Initial value of x | Final value of x | Final value of y
y = ++x;   | 4                  | 5                | 5
y = x++;   | 4                  | 5                | 4
y = --x;   | 4                  | 3                | 3
y = x--;   | 4                  | 3                | 4

-> We can apply increment and decrement only for variables, but not for constant values

Ex:-
int x = 4;
int y = ++4; // X -> C.E.: unexpected type (found: value, required: variable)]

i) Nesting of increment & decrement operations is not allowed otherwise we will get Compile-time Error

Ex:-
int x = 4;
 int y = ++(++x); // X -> C.E.: unexpected type (found: value, required: variable)

ii) We can't apply increment & decrement operators for the final variables

Ex:-
final int x = 4;
 x++; // X -> C.E.: cannot assign a value to final variable x

iii) We can apply increment and decrement operators for every primitive data type except boolean
*/

// Ex:-
        double d = 10.5;
        d++;
        System.out.println(d); // 11.5

        char ch = 'a';
        ch++;
        System.out.println(ch); // 'b'

        boolean b = true;
// b++; // X -> C.E.: operator ++ can't be applied to boolean

        int xInc = 10;
        xInc++;
        System.out.println(xInc); // 11


// Difference b/w b++ & b = b + 1

/*
Ex 1:
byte b = 10;
b++;
System.out.println(b);

Ex 2:
byte b = 10;
 b = b + 1; // X -> C.E.: possible loss of precision (found: int, required: byte)

Ex 3:
byte b = 10;
b = (byte)(b + 1);
System.out.println(b); // 11

Ex 4:
byte a = 10;
byte b = 20;
 byte c = a + b; // X -> C.E.: possible loss of precision (found: int, required: byte)

-> Whenever we are performing any arithmetic operation between two variables a & b, the result type is always:
   Max(int, type of a, type of b)[cite: 78, 79]

-> In the case of increment & decrement operators, the required type casting (internal type casting) is automatically performed by the compiler[cite: 79].
   byte b++;       => b = (byte)(b + 1);
   b += 1;         => b = (type of b)(b + 1);
*/


// Arithmetic Operators (+, -, *, /, %)

/*
-> The arithmetic operations are (+, -, *, /, %).
-> If we are applying any arithmetic operator b/w two variables a and b the result type is always:
   Max(int, type of a, type of b)[cite: 80]

   byte + byte = int
   byte + short = int
   int + long = long
   long + float = float
   double + char = double
   char + char = int


 System.out.println(10 + 10.0); // 20.0
 System.out.println('a' + 'b'); // 195
 System.out.println(100 + 'a'); // 197


 Infinity & NaN (Not a Number)


-> Infinity:
   - In the case of integral arithmetic (int, short, long, byte), there is no way to represent infinity. Hence, if the infinity is result we will always get ArithmeticException (AE = / by zero)[cite: 80].
   - But in case of floating point arithmetic, there is always a way to represent infinity. For this float & double classes contains the following two constants[cite: 81]:
     Positive_Infinity = Infinity
     Negative_Infinity = -Infinity
   - Hence, in the case of float floating point arithmetic we won't get any ArithmeticException.
     System.out.println(10 / 0.0);   // Infinity
     System.out.println(-10 / 0.0);  // -Infinity

-> NaN (Not a Number):
   - In integral arithmetic, there is no way to represent undefined results. Hence, if the result is undefined we will get A.E. in case of integral arithmetic[cite: 81].
     System.out.println(0 / 0); // R.E.: AE = / by zero[cite: 81]
   - But in case of floating point arithmetic, there is a way to represent undefined results. For this float & double classes contains NaN[cite: 81, 82].
   - Hence, eventhough the result is undefined we won't get any Runtime Exception in floating point Arithmetic[cite: 82].
     System.out.println(0.0 / 0.0);   // NaN
     System.out.println(10.0 / 0.0);  // NaN (Wait, 10.0/0.0 is Infinity, 0.0/0.0 or 0/0.0 is NaN)
     System.out.println(-0.0 / 0.0);  // NaN

-> For any x value including NaN, the below expressions always return false:
   x < NaN  -> false
   x <= NaN -> false
   x > NaN  -> false
   x >= NaN -> false
   x == NaN -> false

-> But the below expression returns true:
   x != NaN -> true

-> Special comparisons with float NaN:
   System.out.println(10 > float.NaN);     // false
   System.out.println(10 < float.NaN);     // false
   System.out.println(10 == float.NaN);    // false
   System.out.println(10 != float.NaN);    // true
   System.out.println(float.NaN == float.NaN); // false
   System.out.println(float.NaN != float.NaN); // true

Conclusion about A.E. (ArithmeticException):
-> It is RuntimeException but not Compile-time Error.
-> Possible only in Integral Arithmetic but not Floating point Arithmetic (float, double).
-> The only operators which cause A.E. are / and %.


3. String Concatenation Operator (+)

-> The only overloaded operator in Java is '+' operator.
-> Sometimes it acts as arithmetic addition operator & some time it acts as String arithmetic operator (or) String concatenation operator.

Ex:-
int a = 10, b = 20, c = 30;
String d = "shanth";

System.out.println(a + b + c + d); // 60shanth
System.out.println(a + b + d + c); // 30shanth30
System.out.println(d + a + b + c); // shanth102030
System.out.println(a + d + b + c); // 10shanth2030

-> If at least one operand is String type then '+' operator acts as concatenation otherwise '+' acts as arithmetic operator. Here S.o.p() is evaluated from Left to Right.

Ex:-
int a = 10, b = 20;
String c = "shanth";
// a = b + c; // X -> C.E.: incompatible type: found String, required int
c = a + c;    // ✓

 Equality Operators (==, !=)

-> We can apply equality operators even for object references also.
-> For the two object references r1 and r2, r1 == r2 returns true iff both r1 & r2 are pointing to the same object.
-> i.e., Equality operator (==) is always meant for reference/address comparison.

Ex:-
Thread t1 = new Thread();
Thread t2 = new Thread();
Thread t3 = t1;

System.out.println(t1 == t2); // false
System.out.println(t1 == t3); // true

-> To apply equality operators b/w the object references, compulsory there should be some relationship b/w argument types
-> (either parent to child (or) child to parent (or) same type) otherwise we will get C.E.: Incompatible type.
*/

// Ex:-
        Object o1 = new Object(); // because Object is super class
        Thread t1Ex = new Thread();
        String s1 = new String("shanth");

// System.out.println(t1Ex == s1); // C.E.: Incompatible types: Thread & java.lang.String
        System.out.println(t1Ex == o1);   // false
        System.out.println(s1 == o1);     // false[

/*
-> For any object reference r, if r is pointing to any object, r == null is always false, otherwise r contains null value.
-> So, null == null is always true.

Note:In general, == operator meant for reference comparison whereas equals() method meant for content comparison.

instanceof Operator

-> By using this operator we can check whether the given object is of a particular type or not.
-> Syntax:
   r instanceof C
   - r: reference variable (any reference type)
   - C: class or interface

Ex:-
Short s = 15;
Boolean b;
b = (s instanceof Short); // ✓
// b = (s instanceof Number); // ✓ (depending on relationship)
*/

// Ex:-
        Thread t = new Thread();
        System.out.println(t instanceof Thread);   // true
        System.out.println(t instanceof Object);   // true
        System.out.println(t instanceof Runnable); // true

/*
-> To use instanceof operator, compulsory there should be some relationship b/w argument type, otherwise we will get Compile-time Error saying "Inconvertible type".

Ex:-
Thread t = new Thread();
System.out.println(t instanceof String); C.E.: Inconvertible type (found: Thread, required: String)

-> Whenever we are checking parent object is of child type then we will get false as output.
   Object o = new Object();
   System.out.println(o instanceof String); // false

-> For any class or interface X, null instanceof X always returns "false".
   System.out.println(null instanceof String); // false
*/

// Short-Circuit Operators (&&, ||)

/*
1) We can use these operators just to improve performance of the system.
2) These are exactly same as normal bitwise operators (&, |) except the following difference:

   &, |                                    | &&, ||
   ----------------------------------------|----------------------------------------
   1. Both operands should be evaluated    | 1. 2nd operand evaluation is optional
      always                     |
   2. Relatively low performance           | 2. Relatively high performance
   3. Applicable for both Boolean &        | 3. Applicable only for Boolean types
      integral types                       |

Rules:
1) x && y => y will be evaluated iff x is true.
2) x || y => y will be evaluated iff x is false.

Ex:-
int x = 10;
int y = 15;
if (++x > 10 & ++y < 15) {
    ++x;
} else {
    ++y;
}
System.out.println(x + "---" + y);
*/

// Ex:-
        int xVal = 10;
        if ((++xVal < 10) && (xVal / 0 > 10)) {
            System.out.println("Hello");
        } else {
            System.out.println("Hi"); // Output: Hi (short-circuits, avoids ArithmeticException)
        }
/*
Note:If we replace && with & then result is R.E.: ArithmeticException: / by zero.
*/

// Type Cast Operators

/*
-> There are 2 types of primitive type castings:
   1. Implicit type casting
   2. Explicit type casting

--- Implicit Type Casting ---
1) Compiler is the responsible to perform this type casting.
2) This type casting is required when ever we are assigning smaller data type value to the bigger data type variable.
3) It is also known as "Widening (or) up Casting".
4) No loss of information in this type casting.

-> Possible implicit type casting hierarchy:
   byte -> short -> int -> long -> float -> double
   char -> int

Ex:-
double d = 10;     // Compiler converts int to double automatically
System.out.println(d); // 10.0

int x = 'a';       // Compiler converts char to int automatically
System.out.println(x); // 97

--- Explicit Type Casting ---
1) Programmer is responsible to perform this type casting.
2) It is required when ever we are assigning bigger data type value to the smaller data type variable.
3) It is also known as "Narrowing (or) down Casting".
4) There may be a chance of loss of information in this type casting.

-> Possible explicit type casting direction:
   double -> float -> long -> int -> short -> byte
                             int -> char

Ex:-
byte b = 130; // X -> C.E.: possible loss of precision (found: int, required: byte)
byte b = (byte)130;

System.out.println(b); // -126

-> Whenever we are assigning bigger data type value to the smaller data type variable then the most significant bit will be tossed.

Chained Assignment: We can't perform chained assignment at the time of declaration.

Ex:-
int a = b = c = d = 20; // X -> C.E.
C.E.: Cannot find symbol
Symbol: variable b
Location: class Test

Correct way:
int a, b, c, d;
a = b = c = d = 20; // ✓

3. Compound Assignment Operators: Sometimes we can mix assignment operator with some other operator to form compound assignment operator.

Ex:-
int a = 10;
a += 20; // equivalent to: a = (type of a)(a + 20)
System.out.println(a); // 30

-> The following are various possible compound assignment operators in Java:
   +=, -=, *=, /=, %=, &=, ^=, |=, <<=, >>=, >>>=

Nesting of Conditional Operators (? :)

-> Nesting of conditional operator is possible.

Ex:-
int a = 10, b = 20;
int x = (a > 50) ? 777 : ((b > 100) ? 888 : 999);
System.out.println(x); // 999

int a = 10, b = 20;
byte c = (true) ? 40 : 50;   // ✓
byte c = (false) ? 40 : 50;  // ✓
byte c = (a < b) ? 40 : 50; // X -> C.E.: possible loss of precision (found: int, required: byte)
(because compile-time vs run-time evaluation)

new Operator vs newInstance()

--- new operator ---
-> It is an operator in Java.
-> We can use it to create object if we know class name at beginning.
-> To use it, class need not require to contain no-arg constructor.
-> At run time if class file not available then we will get R.E.: NoClassDefFoundError.

--- newInstance() ---
-> It is a method present in java.lang.Class.
-> We can use it to create object if we don't know class name at beginning and if it is available dynamically at run time.
-> To use it, compulsory class should contain no-arg constructor otherwise we will get R.E.: InstantiationException (or ClassNotFoundException).
-> We can use these operator for declaring & creating arrays.
*/
    }
}
