import java.util.*;
public class c3_SET3{
public static void main(String[] args){
Scanner SC = new Scanner(System.in);

System.out.println("");
System.out.println("____________________________________");
System.out.println("THE GIVEN NUMBER IS PRIME");
System.out.println("____________________________________");
System.out.println("");
System.out.println("Enter the number : ");
int n1 = SC.nextInt();
if((n1%1) == 0){
if((n1%n1) == 0){
System.out.println("The given number "+n1+" is Prime");
}
}
else{
System.out.println("The given number is not prime");
}

System.out.println("");
System.out.println("____________________________________");
System.out.println("PRINT THE PRIME NUMBER FROM 1 TO N");
System.out.println("____________________________________");
System.out.println("");
System.out.println("Enter the limit (N) : ");
int n2 = SC.nextInt();
for(int i=0; i<=n2; i++){
if((n2%1)==0){
if((n2%n2)==0){
System.out.println(i+" ");
}
}
else{
System.out.println("Invalid Input");
}
}



}
}
