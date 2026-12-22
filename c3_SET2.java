import java.util.*;
public class c3_SET2{
public static void main(String[] args){

Scanner SC = new Scanner(System.in);

System.out.println("");
System.out.println("____________________________________");
System.out.println("SUM OF DIGITS OF A GIVEN NUMBER");
System.out.println("____________________________________");
System.out.println("");
System.out.println("Enter the number : ");
int in = SC.nextInt();
int total = 0;
while(in > 0){
int lst = in % 10;
total = total + lst;
in = in / 10;
}
System.out.println(total);

System.out.println("");
System.out.println("____________________________________");
System.out.println("NUMBER OF DIGITS OF A GIVEN NUMBER");
System.out.println("____________________________________");
System.out.println("");
System.out.println("Enter the number : ");
int num = SC.nextInt();
int count = 0;
while(num > 0){
count++;
num = num / 10;
}
System.out.println(count);

System.out.println("");
System.out.println("____________________________________");
System.out.println("RVERSE THE NUMBER OF DIGITS OF A GIVEN NUMBER");
System.out.println("____________________________________");
System.out.println("");
System.out.println("Enter the number : ");
int n = SC.nextInt();
int temp = 0;
while(n > 0){
temp = n % 10;
System.out.print(temp);
n = n / 10;
}

System.out.println("");
System.out.println("____________________________________");
System.out.println("THE FIRST DIGIT OF A GIVEN NUMBER");
System.out.println("____________________________________");
System.out.println("");
System.out.println("Enter the number : ");
int nm = SC.nextInt();
int Temp = 0;
while(nm > 10){
nm = nm / 10;
}
System.out.println("First digit : "+nm);

System.out.println("");
System.out.println("____________________________________");
System.out.println("THE LAST DIGIT OF A GIVEN NUMBER");
System.out.println("____________________________________");
System.out.println("");
System.out.println("Enter the number : ");
int NUM = SC.nextInt();
NUM = NUM % 10;
System.out.println("Last digit : "+NUM);

System.out.println("");
System.out.println("_______________________________________________");
System.out.println("SUM OF THE FIRST & LAST DIGIT OF A GIVEN NUMBER");
System.out.println("_______________________________________________");
System.out.println("");
System.out.println("Enter the number : ");
int nm1 = SC.nextInt();
int tem = nm1 % 10;
int Sum = 0;
while(nm1 > 10){
nm1 = nm1 / 10;
}
Sum = nm1 + tem;
System.out.println("Sum : "+Sum);

System.out.println("");
System.out.println("____________________________________");
System.out.println("PRODUCT OF DIGITS OF A GIVEN NUMBER");
System.out.println("____________________________________");
System.out.println("");
System.out.println("Enter the number : ");
int IN = SC.nextInt();
int Total = 1;
while(IN > 0){
int last = IN % 10;
Total = Total * last;
IN = IN / 10;
}
System.out.println(Total);




}
}