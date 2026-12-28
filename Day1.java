import java.util.*;
public class Day1{
public static void main(String[] args) {
      //1. print name,branch,college name  
    System.out.println("Radhika Gurjar\n");
    System.out.println("CSE\n");
    System.out.println("Medicaps University\n");

     // 2.declare 1 variable of each type & print
     int a=10;
     char ch='A';
        float f=10.5f;
        double d=10.5;
        boolean b=true;
        long l=1000000000L;
        byte by=127;
        System.out.println("int: "+a + " , " + "char: "+ch + " , " + "float: "+f + " , " + "double: "+d + " , " + "boolean: "+b + " , " + "long: "+l + " , " + "byte: "+by);
      
   // for(int i=1; i<=10; i++){
    //System.out.println(5 + " * " + i + " = " + (5*i));

//3. take input & print perimeter & area ot rect
int le=10, w=5;
int peri=2*(le+w);
int area=le*w;
System.out.println("perimeter: "+peri + " , " + "area: "+area);

// 4.take input and print SI
int P=1000,R=5, t=2;
int SI=(P*R*t)/100;
System.out.println("Simple Interest: "+SI);

    //5. take arr and print first ,last,& size
    Scanner sc=new Scanner(System.in);
int[] arr=new int[5];
for(int i=0; i<5; i++){
    arr[i]=sc.nextInt();   
}
System.out.println("first"+arr[0] + " last" + arr[5-1] + " length" +arr.length);
}
}