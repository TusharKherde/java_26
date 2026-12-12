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
System.out.println("");
System.out.println("______________________________________________________");

System.out.println("THE OLDEST OF THREE BROTHERS BASED ON THEIR AGE");
System.out.println("Enter the age of 1st brother : ");
int age4 = SC.nextInt();
System.out.println("Enter the age of 2nd brother : ");
int age5 = SC.nextInt();
System.out.println("Enter the age of 3rd brother : ");
int age6 = SC.nextInt();
if(age4 > age5 && age5 > age6){
System.out.println("The 1st brother is the oldest one");
}
else if(age4 < age5 && age5 > age6){
System.out.println("he 2nd brother is the oldest one");
}
else if(age4 < age5 && age5 < age6){
System.out.println("he 3rd brother is the oldest one");
}
System.out.println("");
System.out.println("______________________________________________________");

System.out.println("CHECK IF THE YEAR IS LEAP YEAR");
System.out.println("Enter the year");
double year = SC.nextInt();
if((year % 4) == 0){
if((year % 100) == 0){
if((year % 400) == 0){
System.out.println("It is a leap year");
}
else{
System.out.println("It is not a leap year");
}
}
else{
System.out.println("It is not a leap year");
}
}
else{
System.out.println("It is not a leap year");
}
System.out.println("");
System.out.println("______________________________________________________");

System.out.println("CHECK IF THE NUMBER IS DIVISIBLE BY 5 AND 11");
System.out.println("Enter any number : ");
double N = SC.nextDouble();
if((N % 5) == 0){
if((N % 11) == 0){
System.out.println("The number is divisibe by 5 and 11");
}
else{
System.out.println("Not divisible by 11");
}
}
else{
System.out.println("Not divisible by 5");
}
System.out.println("");
System.out.println("______________________________________________________");

System.out.println("CHECK WHETHER THE NUMBER IS DIVISIBLE BY EITHER 3 OR 7");
System.out.println("Enter any number : ");
double n = SC.nextDouble();

if((n % 3) == 0){
System.out.println("The number is divisible by 3");
}
else if(n % 7 == 0){
System.out.println("The number is divisible by 7");
}
else{
System.out.println("Not divisible by both");
}
System.out.println("");
System.out.println("______________________________________________________");

System.out.println("CHECK IF THE INPUT NUMBER IS OF TWO, THREE OR FOUR DIGIT");
System.out.println("Enter a number : ");
int NUM = SC.nextInt();
int count = 0;
while(NUM != 0){
NUM = NUM/10;
count++;
}
if(count == 1){System.out.println("The no if of one digit");}
if(count == 2){System.out.println("The no if of two digit");}
if(count == 3){System.out.println("The no if of three digit");}
if(count == 4){System.out.println("The no if of Four digit");}
System.out.println("");
System.out.println("______________________________________________________");

System.out.println("CHECK IF A NUMBER IS DIVISIBLE BY 2 BUT NOT 5");
System.out.println("Enter any number : ");
double A = SC.nextDouble();
if((A % 2) == 0){
if((A % 5) != 0){
System.out.println("The number is divisible by 2 but not 5");
}else{
System.out.println("The number is divisible by both");
}
}
else{ 
System.out.println("the number is not divisible by 2");
}
System.out.println("");
System.out.println("______________________________________________________");

System.out.println("CHECK IF THE PERSON IS ELIGIBLE FOR A SCHOLARSHIP BASED ON MARKS AND FAMILY INCOME");
System.out.println("Enter your Marks out of 500 : ");
double marks = SC.nextDouble();
System.out.println("Enter your family income : ");
double income = SC.nextDouble();
if(marks > 150 && income <= 100000){
System.out.println("You are eligible for Scholarship");
}
else{
System.out.println("You are not eligible for Scholarship");
}
System.out.println("");
System.out.println("______________________________________________________");


}
}