public class PrimitiveTypesDemo {
    public static void main(String[] args) {
        // Integral type

        // byte datatype is best suitable if we want to handle data in terms of streans either from the file or from the network
        byte bVal = 120; //size=8bits  -128 to 127

//        byte b=130; //possible lossy conversion, found:int, Required:byte
//        byte b2=123.456;//possible lossy conversion, found:double, Required:byte
//        byte b3=true;//possible lossy conversion, found:boolean, Required:byte
//        byte b4="durga";//possible lossy conversion, found:java.lang.String, Required:byte


        //it is using 16-bit processors like 8086 but this processors are outdated hence short is also outdated
        short sVal = 32000;//size=16 bits  -2^15 to -2^15 - 1 [-3276 to 32767]

//        short s=32768;//possible lossy conversion, found:int, Required:short
//        short s2=123.456;//possible lossy conversion, found:double, Required:short
//        short s3=true;//possible lossy conversion, found:boolean, Required:short

        int iVal = 2147483647; //4-bytes  -2^31 to 2^31 -1 [-2147483648 to 2147483647]
        long lVal = 9223372036854775807L;//8-bytes -2^63 to 2^63 -1 L explicitly instructs the compiler to treat the literal as a long

        // Floating-point types
        float fVal = 123.456f;//4-bytes f is mandatory because literal decimals default to double
        double dVal = 123456.789d;//8-bytes appending d is optional but explicit

        // Character and Boolean types
        char cVal = 'A';
        boolean isValid = true;

        System.out.println("Byte value: " + bVal);
        System.out.println("Short value: " + sVal);
        System.out.println("Int value: " + iVal);
        System.out.println("Long value: " + lVal);
        System.out.println("Float value: " + fVal);
        System.out.println("Double value: " + dVal);
        System.out.println("Char value: " + cVal);
        System.out.println("Boolean value: " + isValid);
    }
}