public class CommandLine {
    public static void main(String[] args){
        // ==========================================
// Command-Line Arguments
// ==========================================

/*
-> The arguments which are passing from Command prompt are called Command Line arguments[cite: 62].
-> The main objective of command line arguments are we can customize the behavior of the main()[cite: 62].

Ex:-
java Test x y z
- args[0] -> "x"
- args[1] -> "y"
- args[2] -> "z"
- args.length -> 3[cite: 62]
*/

        class TestCommandLine1 {
            public static void main(String[] args) {
                for (int i = 0; i < args.length; i++) {
                    System.out.println(args[i]);
                }
            }
        }

/*
Execution examples:
1) java Test
   o/p: (nothing printed, loop doesn't run)
2) java Test x y
   o/p:
   x
   y
3) java Test x y z
   o/p:
   x
   y
   z
*/

/*
-> Within the main(), command line arguments are available in String form[cite: 64].
*/

        class TestCommandLineArgsConcat {
            public static void main(String[] args) {
                System.out.println(args[0] + args[1]);
            }
        }

/*
Execution:
java Test 10 20
o/p: 1020 (String concatenation, not addition)[cite: 65]
*/

/*
-> Space is the separator between command-line arguments. If the command-line arguments itself contain space then we should enclose with in double quotes (" ")[cite: 65].

Ex:-
class TestSpace {
    public static void main(String[] args) {
        System.out.println(args[0]); // Note Book
    }
}
Run: java Test "Note Book"[cite: 65]
*/

/*
-> We can reassign command-line arguments inside code:
*/

        class TestReassignArgs {
            public static void main(String[] args) {
                String[] argh = {"A", "B"};
                args = argh;
                for (String s1 : args) {
                    System.out.println(s1);
                }
            }
        }

/*
Execution & Output:
java Test x y
o/p:
A
B

java Test x y z
o/p:
A
B

java Test
o/p:
A
B
*/

/*
Note: The maximum allowed no. of command line arguments is 2147483647, min. is 0[cite: 65].
*/
        // ==========================================
// Java Coding Standards
// ==========================================

/*
-> Whenever we are creating the code it is highly recommended to follow coding conventions. The name of the method or class should reflect the purpose of functionality of that component[cite: 66].

Ex:-
package com.dugasoft.demo;

public class Calculator {
    public static int sum(int number1, int number2) {
        return number1 + number2;
    }
}
*/


// ==========================================
// 1. Coding Standards for Classes :-
// ==========================================

/*
-> Usually class names are Nouns, should start with Uppercase letter & if it contains multiple words every inner word should start with Uppercase letter[cite: 66].
-> Ex:- Student, Customer, String, StringBuffer[cite: 67].
*/


// ==========================================
// 2. Coding Standards for Interfaces :-
// ==========================================

/*
-> Usually interface names are Adjectives, should start with Uppercase letter & if it contains multiple words every inner word should start with Uppercase letter[cite: 67].
-> Ex:- Runnable, Serializable, Cloneable, Movable[cite: 67].

Note:
-> Throwable is a class but not interface. It acts as a root class for all Java Exceptions & Errors[cite: 67].
*/


// ==========================================
// 3. Coding Standards for Methods :-
// ==========================================

/*
-> Usually method names are either Verbs or Verb-noun combination. Should start with Lowercase letter & if it contains multiple words every inner word should start with Uppercase letter (Camelcase)[cite: 67].
-> Ex:-
   - run()        -> Verbs
   - sleep()      -> Verbs
   - eat()        -> Verbs
   - init()       -> Verbs
   - getName()    -> Verb + Noun
   - setSalary()  -> Verb + Noun
   - wait()
   - join()
*/


// ==========================================
// 4. Coding Standards for Variables :-
// ==========================================

/*
-> Usually the variable names are Nouns. Should start with Lowercase character & if it contains multiple words, every inner word should start with uppercase character (Camelcase)[cite: 68, 69].
-> Ex:- name, rollNo, mobileNumber[cite: 68, 69].
*/


// ==========================================
// 5. Coding Standards for Constants :-
// ==========================================

/*
-> Usually the constants are Nouns. Should contain only Uppercase characters. If it contains multiple words, these words are separated with "_" symbol[cite: 69].
-> We can declare constants by using static & final modifiers[cite: 70].
-> Ex:-
   MAX_VALUE
   MIN_VALUE
   MAX_PRIORITY
   MIN_PRIORITY
*/


// ==========================================
// Java Bean Coding Standards
// ==========================================

/*
-> A Java bean is a simple Java class with private properties & public getter & setter methods[cite: 71].

Ex:-
*/
        class StudentBean {
            private String name; // private property[cite: 71]

            // Setter method
            public void setName(String name) {
                this.name = name;
            }

            // Getter method
            public String getName() {
                return name;
            }
        }
/*
(Note: Ending with 'Bean' is not official convention from SUN[cite: 71].)
*/

/*
Syntax for Setter Method:
-> The method name should be prefixed with "set". Compulsory the method should take some argument. Return type should be void[cite: 72].

Syntax for Getter Method:
-> The method name should be prefixed with "get".
-> It should be no argument method[cite: 72].
-> Return type should not be void[cite: 72].

Note:
-> For the boolean property the getter method can be prefixed with either get or is. Recommended to use is[cite: 72].

Ex:-
*/
        class BooleanBeanExample {
            private boolean empty;

            public boolean getEmpty() {
                return empty;
            }

            public boolean isEmpty() { // Recommended for boolean
                return empty;
            }
        }


// ==========================================
// Coding Standards for Listeners
// ==========================================

/*
To Register a Listener:
-> Method name should be prefix with add[cite: 73].
-> After add whatever we are taking, that argument should be same[cite: 73].

Ex:-
1) public void addMyActionListener(MyActionListener e)          // ✓[cite: 73]
2) public void registerMyActionListener(MyActionListener e)     // X[cite: 73]
3) public void addMyActionEventListener(Listener e)             // X[cite: 73]

To Unregister a Listener:
-> The rule is same as above, except method name should be prefix with remove[cite: 73].

Ex:-
1) public void removeMyActionListener(MyActionListener e)        // ✓[cite: 73]
2) public void unregisterMyActionListener(MyActionListener e)    // X
3) public void deleteMyActionListener(MyActionListener e)         // X

Note!:
-> In Java bean coding standards & Listener concept 'i' [naming/case conventions] is compulsory[cite: 73].
*/
    }
}
