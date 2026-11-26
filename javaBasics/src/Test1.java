class Calculator{
    int a;
    public int add(){
        System.out.println("i add");
        return 0;
    }
}
class Test1 {
    public static void main(String a[]){
        System.out.println("hello world");
        Calculator cal=new Calculator();
        cal.add();
        StringBuffer sb=new StringBuffer("chandu");
        System.out.println(sb.capacity());//length+16
        System.out.println(sb.length());
    }
}
//for compilation :PS D:\JAVA\javaBasics\src> javac Test1.java: javac Test1.java -> Test1.class is created which is byte code
//for run :PS D:\JAVA\javaBasics\src> java Test1: java Test1 => jvm(java virtual machine)
//jre(java runtime enviroment), jvm is part of jre