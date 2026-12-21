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

System.out.println("");
System.out.println("__________________________________");
System.out.println("SUM OF NUMBERS FROM 1 TO N");
System.out.println("__________________________________");
System.out.println("");
System.out.println("Enter number : ");
int N = SC.nextInt();
int total=0;
for(int i=1; i<=N; i++){
total = total + N;
}
System.out.println("Sum = "+total);

System.out.println("");
System.out.println("__________________________________");
System.out.println("SUM OF EVEN NUMBERS FROM 1 TO N");
System.out.println("__________________________________");
System.out.println("");
System.out.println("Enter number : ");
int Num = SC.nextInt();
int Total=0;
for(int i=1; i<=Num; i++){
if((i%2)==0){
Total = Total + i;
}
}
System.out.println("Sum of even numbers = "+Total);

System.out.println("");
System.out.println("__________________________________");
System.out.println("SUM OF ODD NUMBERS FROM 1 TO N");
System.out.println("__________________________________");
System.out.println("");
System.out.println("Enter number : ");
int NUM = SC.nextInt();
int TOTAL=0;
for(int i=1; i<=NUM; i++){
if((i%2)!=0){
TOTAL = TOTAL + i;
}
}
System.out.println("Sum of odd numbers = "+TOTAL);

System.out.println("");
System.out.println("____________________________________");
System.out.println("NUMBERS DIVISIBLE BY 5 FROM 1 TO 100");
System.out.println("____________________________________");
System.out.println("");
for(int i=1; i<=100; i++){
if((i%5)==0){
System.out.print(i+" ");
}
}

System.out.println("");
System.out.println("____________________________________");
System.out.println("SQUARES OF NUMBERS FROM 1 TO N");
System.out.println("____________________________________");
System.out.println("");
System.out.println("Enter your number : ");
int in = SC.nextInt();
for(int i=0; i<=in; i++){
int sq = i*i;
System.out.print(sq+" ");
}


}
}