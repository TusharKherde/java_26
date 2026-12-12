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
System.out.println("");
System.out.println("______________________________________________________");

System.out.println("FIND THE SMALLEST AMONG THREE NUMBERS");
System.out.println("Enter a number : ");
double num4 = SC.nextInt();
System.out.println("Enter another number : ");
double num5 = SC.nextInt();
System.out.println("Enter third number : ");
double num6 = SC.nextInt();
if(num1 < num2 && num2 < num3){
System.out.println("The 1st one is the Smallest number");
}
else if(num1 > num2 && num2 < num3){
System.out.println("The 2nd one is the Smallest number");
}
else if(num1 > num2 && num2 > num3){
System.out.println("The 3rd one is the Smallest number");
}
System.out.println("");
System.out.println("______________________________________________________");

System.out.println("THE YOUNGEST OF THREE BROTHERS BASED ON THEIR AGE");
System.out.println("Enter the age of 1st brother : ");
int age1 = SC.nextInt();
System.out.println("Enter the age of 2nd brother : ");
int age2 = SC.nextInt();
System.out.println("Enter the age of 3rd brother : ");
int age3 = SC.nextInt();
if(age1 < age2 && age2 < age3){
System.out.println("The 1st brother is the youngest one");
}
else if(age1 > age2 && age2 < age3){
System.out.println("he 2nd brother is the youngest one");
}
else if(age1 > age2 && age2 > age3){
System.out.println("he 3rd brother is the youngest one");
}

}
}