public class LiteralsDemo {
    public static void main(String[] args) {

        //A literal is a constant value assigned directly to a variable.

        // Decimal Literal
        int decimalValue = 10;

        // Octal Literal (prefixed with 0) -> equivalent to decimal 8
        int octalValue = 010;

        // Hexadecimal Literal (prefixed with 0x) -> equivalent to decimal 16
        int hexValue = 0x10;

        // Character using Unicode escape sequence
        char unicodeChar = '\u0061'; // represents 'a'

        System.out.println("Decimal 10 representation: " + decimalValue);
        System.out.println("Octal 010 representation: " + octalValue);
        System.out.println("Hexadecimal 0x10 representation: " + hexValue);
        System.out.println("Unicode character '\u0061': " + unicodeChar);

        // ERROR 1: Unclosed character literal or multiple characters in single quotes
        // char ch1 = 'ab';
        // Compile-time Error: unclosed character literal[cite: 19]

        // ERROR 2: Out of range integer assigned to char (Max range is 65535)
        // char ch2 = 70000;
        // Compile-time Error: possible loss of precision (found: int, required: char)[cite: 20]

        // ERROR 3: Malformed Unicode escape sequence (missing semicolon or improper hex digits)
        // char ch3 = '\uabcd'; // This is valid, but missing a digit or formatting incorrectly:
        // char ch4 = '\uabc'; // Compile-time Error: malformed \uxxxx encoding

        // Correct Usage:
        char validChar = 'a';
        System.out.println("Chars: " + validChar);
    }
}
//byte ->short -> int -> long -> float -> double
//1B      2B      4B      8B      4B       8B
//char -> int
//2B