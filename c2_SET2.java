import java.util.*;
public class c2_SET2{
public static void main(String[] args){
Scanner SC = new Scanner(System.in);
System.out.println("FIND THE GREATEST AMONG THREE NUMBERS");
System.out.println("Enter a number : ");
double num1 = SC.nextInt();
System.out.println("Enter another number : ");
double num2 = SC.nextInt();
System.out.println("Enter third number : ");
double num3 = SC.nextInt();
if(num1 > num2 && num2 > num3){
System.out.println("The 1st one is the largest number");
}
else if(num1 < num2 && num2 > num3){
System.out.println("The 2nd one is the largest number");
}
else if(num1 < num2 && num2 < num3){
System.out.println("The 3rd one is the largest number");
}

}
}