// A name in java program is called identifier, it can be class name or variable name or methode name or label name
//a to z , A to Z , 0 to 9 , _ , $
// there is no lenth limit for java identifiers but it is not recommended to take more thatn 15 lenth
//reserved words cant be used as identifiers
public class IdentifierDemo { //class name: IdentifierDemo
   public static void main(String[] args){ //methode name: main

      int $salary=5000;
      int all_member=12;
      int _$_$=15;
      int total123=5;
//      System.out.println($salary ,all_member,_$_$,total123);

      //If you want to print multiple values in System.out.println(), you must concatenate them into a single string:
      System.out.println($salary + " " + all_member + " " + _$_$ + " " + total123);

      //compilation error
//      int 098$_10=23;
//      int 123total=43;  //identifier cant starts with digit
//      int all#=13;

      //case sensitive
      int Number=10;
      int NUMBER=26;
      int NumBer=30;

      System.out.println(Number+ ""+NUMBER+ " "+NumBer);
   }
}