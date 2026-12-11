import java.util.*;
public class c2_SET1{
public static void main(String[] args){
Scanner SC = new Scanner(System.in);
System.out.println("__________________________________________________________");
System.out.println("CHECKING IF THE NUMBER IS POSITIVE OR NEGATIVE");
System.out.println("Enter a number :");
int num1 = SC.nextInt();
if (num1 >= 0){
System.out.println("The number is positive");
}
else{
System.out.println("The number is negative");
}
System.out.println("");
System.out.println("__________________________________________________________");
System.out.println("CHECK WHETHER A NUMBER IS EVEN OR ODD");
System.out.println("Enter the number : ");
int num2 = SC.nextInt();
int res = num2 % 2;
if (res == 0){
System.out.println("The number is even");
}
else{
System.out.println("The number is odd");
}

System.out.println("");
System.out.println("__________________________________________________________");
System.out.println("CHECKING IF A NUMBER IS ZERO OR NON-ZERO");
System.out.println("Enter a number : ");
int num3 = SC.nextInt();
if(num3 == 0){
System.out.println("The number is a zero");
}
else{
System.out.println("The number is Non-zero");
}
System.out.println("");
System.out.println("__________________________________________________________");
System.out.println("CHECKING THE GREATEST OF TWO NUMBERS");
System.out.println("Enter a number : ");
int num4 = SC.nextInt();
System.out.println("Enter another number : ");
int num5 = SC.nextInt();
if(num4 > num5){
System.out.println("The 1st number is greater");
}
else{
System.out.println("The 2nd number is greater");
}
System.out.println("");
System.out.println("__________________________________________________________");
System.out.println("CHECKING THE SMALLEST OF TWO NUMBERS");
System.out.println("Enter a number : ");
int num6 = SC.nextInt();
System.out.println("Enter another number : ");
int num7 = SC.nextInt();
if(num6 < num7){
System.out.println("The 1st number is Smallest");
}
else{
System.out.println("The 2nd number is Smallest");
}
System.out.println("");
System.out.println("__________________________________________________________");
System.out.println("CHECKING THE ELIGIBILITY OF VOTING");
System.out.println("Enter your age : ");
int age = SC.nextInt();
if (age >= 18){
System.out.println("You are eligible for voting");
}
else{
System.out.println("You are not eligible for voting");
}
System.out.println("");
System.out.println("__________________________________________________________");
System.out.println("CHECK IF A PERSON IS ELIGIBLE FOR DRIVERS LICENSE");
System.out.println("Enter your age : ");
int Age = SC.nextInt();
if(Age >= 16){
System.out.println("You are eligible for gearless two wheeler with 50CC");
}
else if(Age >= 18){
System.out.println("You are eligible for Standard license for car and two wheeler (LMV)");
}
else{
System.out.println("You are not eligible for a license");
}
System.out.println("");
System.out.println("__________________________________________________________");
System.out.println("CHECK IF THE STUDENT PASSED OR FAILED");
System.out.println("Enter your marks gained : ");
double gained = SC.nextInt();
System.out.println("Enter total marks : ");
double total = SC.nextInt();
System.out.print("If the passing is of 30% then ");
double percentage = (gained / total) * 100;
if(percentage < 30){
System.out.println("the Student failed the exam");
}
else{
System.out.println("the Student passed the exam");
}
System.out.println("");
System.out.println("__________________________________________________________");
System.out.println("CHECK IF THE NUMBER IS DIVISIBLE BY 5");
System.out.println("Enter the number : ");
int num8 = SC.nextInt();
int div = num8%5;
if(div == 0){
System.out.println("The number is divisible by 5");
}
else{
System.out.println("The number is not divisible by 5");
}
System.out.println("");
System.out.println("__________________________________________________________");
System.out.println("CHECK IF A NUMBER IS DIVISIBLE BY BOTH 3 AND 7");
System.out.println("Enter the number : ");
int num9 = SC.nextInt();
int div3 = num9%3;
int div7 = num9%7;
if(div3 == 0){
if(div7 == 0){
System.out.println("The number is divisible by 3 and 7 both");
}
else{
System.out.println("The number is not divisible by 7");
}
}
else{
System.out.println("The number is not divisible by 3 and 7");
}
System.out.println("");
System.out.println("__________________________________________________________");

}
}