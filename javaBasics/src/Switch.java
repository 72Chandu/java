public class Switch {
    public static void main(String[] args){

/*
-> Until 1.4v the allowed datatypes for switch argument are:
   - byte
   - short
   - int
   - char

-> But from 1.5v onwards in addition these the corresponding wrapper classes (Byte, Short, Character, Integer) & enum types are allowed.
-> From 1.7v onwards String type is also allowed.

   1.4v       | 1.5v         | 1.7v
   -----------|--------------|-----------
   byte       | Byte         |
   short      | Short        |
   char       | Character    | String
   int        | Integer      |
              | enum         |

-> If we are passing any other type we will get Compile-time Error.
-> Every case label should be a valid Compile-time Constant. If we are taking a variable as case label we will get Compile-time Error.

Ex:-
int x = 10;
int y = 20;
switch (x) {
    case 10:
        System.out.println("10");
        break;
    case y: // C.E.: Constant expression required (unless y is final)
        System.out.println("20");
        break;
}

-> If we declare y as final (final int y = 20;), then we won't get any Compile-time Error.
-> Expressions are allowed for both switch argument & case label, but case label should be a Constant Expression.
*/

/*
-> Duplicate case labels are not allowed.

Ex:-
int x = 10;
switch (x) {
    case 97:
        System.out.println("97");
        break;
    case 98:
        System.out.println("98");
        break;
    case 99:
        System.out.println("99");
        break;
    // case 'a': // C.E.: duplicate case label ('a' is 97)
    //     System.out.println("a");
    //     break;
}

Summary of Case Labels:
1. It should be Compile-time Constant.
2. Expressions are also allowed but should be Constant Expression.
3. Value should be within the range of switch argument type.
4. Duplicates are not allowed.

-> Within the switch statement if any case is matched from that case onwards all statements will be executed until break statement or end of the switch. This is called fall-through inside switch.

Ex:-
switch (x) {
    case 0:
        System.out.println("0");
    case 1:
        System.out.println("1");
        break;
    case 2:
        System.out.println("2");
    default:
        System.out.println("def");
}

-> Fall-through inside switch is useful to define some common action for several cases.

Ex:-
switch (x) {
    case 3:
    case 4:
    case 5:
        System.out.println("Summer");
        break;
    case 6:
    // ...
}
*/

/*
-> Introduced in 1.5v.
-> This is the most convenient loop to retrieve the elements of Arrays & Collections.

Ex:- Print elements of single dimensional array by using general & enhanced for loops
*/
        int[] arrSingle = {10, 20, 30, 40, 50};

// 1. General For-loop:
        for (int i = 0; i < arrSingle.length; i++) {
            System.out.println(arrSingle[i]);
        }

// 2. For-each loop:
        for (int xElem : arrSingle) {
            System.out.println(xElem);
        }

/*
Ex:- Print the elements of 2D int array by using general & for-each loop
*/
        int[][] arr2D = {{10, 20, 30}, {40, 50}};

// 1. General For-loop:
        for (int i = 0; i < arr2D.length; i++) {
            for (int j = 0; j < arr2D[i].length; j++) {
                System.out.println(arr2D[i][j]);
            }
        }

// 2. For-each loop:
        for (int[] xArr : arr2D) {
            for (int yElem : xArr) {
                System.out.println(yElem);
            }
        }

/*
-> Even though for-each loop is more convenient to use, but it has the following limitations:
   1) It is not a general purpose loop.
   2) It is applicable only for Arrays & Collections.
   3) [Read-only nature: by using for-each loop we should retrieve all values, but cannot modify underlying array/collection elements directly].
*/
    }
}
