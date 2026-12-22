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




}
}