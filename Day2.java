import java.util.Scanner;

public class Day2 {
    public static void main(String[] abc){
        Scanner sc=new Scanner(System.in);
 System.out.println("Enter the number:");

/* 
//check even or odd no. 
 int n=sc.nextInt();
 if(n%2==0){
    System.out.println("Even number");
 }
 else{
    System.out.println("Odd number");
 } 


    //sum of digits of a number
    int n=sc.nextInt();
    int sum=0;
    while(n>0){
        sum=sum+(n%10);
        n=n/10;
    }
    System.out.println("Sum of digits: "+sum);
    }
    
    // larget in array using for each loop
    int n=sc.nextInt();
    int[] arr=new int[n];
    for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
    }
    int max=arr[0];
    for(int i:arr){
        if(i>max){
            max=i;
        }
    }
    System.out.println("Largest element in the array: "+max);
}
    */

// print name of days using switch case
int day=sc.nextInt();

switch(day){
    case 1:
        System.out.println("Monday");
        break;
    case 2:
        System.out.println("Tuesday");
        break;
    case 3:
        System.out.println("Wednesday");
        break;
    case 4:
        System.out.println("Thursday");
        break;
    case 5:
        System.out.println("Friday");
        break;
    case 6:
        System.out.println("Saturday");
        break;
    case 7:
        System.out.println("Sunday");
        break;
    default:
        System.out.println("Invalid day");
}
    
}
}
