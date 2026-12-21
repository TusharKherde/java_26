import java.util.*;
public class c3_SET1{
public static void main(String[] args){
Scanner SC = new Scanner(System.in);

System.out.println("__________________________________");
System.out.println("PRINT NO FORM 1 TO 10");
System.out.println("__________________________________");
System.out.println("");
for(int i=1; i<=10; i++){
System.out.print(i+" ");
}

System.out.println("");
System.out.println("__________________________________");
System.out.println("PRINT NO FORM 10 TO 1");
System.out.println("__________________________________");
System.out.println("");
for(int i=10; i>0; i--){
System.out.print(i+" ");
}

System.out.println("");
System.out.println("__________________________________");
System.out.println("PRINT EVEN NO FROM 1 TO 100");
System.out.println("__________________________________");
System.out.println("");
for(int i=2; i<=100; i++){
if((i%2)==0){
System.out.print(i+" ");
}
}

System.out.println("");
System.out.println("__________________________________");
System.out.println("PRINT ODD NO FROM 1 TO 100");
System.out.println("__________________________________");
System.out.println("");
for(int i=1; i<=100; i++){
if((i%2)!=0){
System.out.print(i+" ");
}
}

System.out.println("");
System.out.println("__________________________________");
System.out.println("PRINT MULTIPLICATION TABLE OF A GIVEN NUMBER");
System.out.println("__________________________________");
System.out.println("");
System.out.println("Enter any number : ");
int num = SC.nextInt();
int table = 0;
for(int i=1; i<=10; i++){
table = i * num;
System.out.println(num+" X "+i+" = "+table);
}





}
}