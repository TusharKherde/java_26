import java.util.*;

public class c2_SET4{
public static void main(String[] args){
Scanner SC = new Scanner(System.in);
System.out.println("CHECK IF THE SIDES FORM A VALID TRIANGLE");
System.out.println("Enter the three sides : ");
double S1 = SC.nextDouble();
double S2 = SC.nextDouble();
double S3 = SC.nextDouble();
if(S1>0 && S2>0 && S3>0 && (S1+S2>S3) && (S1+S3>S2) && (S3+S2>S1)){
System.out.println("The triangle is valid");
}
else{
System.out.println("The triangle is not valid");
}
System.out.println("");
System.out.println("_____________________________________________________");

System.out.println("CHECK IF THE INPUT TRIANGLE IS EQUILATERAL, ISOCELES, ");
System.out.println("SCALANE AND RIGHT ANGLED TRIANGLE");
System.out.println("Enter the three sides of a triangle : ");
double s1 = SC.nextDouble();
double s2 = SC.nextDouble();
double s3 = SC.nextDouble();
if(s1 == s2 && s2 == s3 && s1 == s3){
System.out.println("The tringle is an equilateral trangle");
}
else if(s1 == s2 || s2 == s3 || s1 == s3){
System.out.println("The trianle is an isosceles triangle");
}
else if(s1 != s2 || s2 != s3 || s1 != s3){
System.out.println("The trianle is a scalane triangle");
}
else if(s1*s1 + s2*s2 == s3*s3 || s1*s1 + s3*s3 == s2*s2 || s3*s3 + s2*s2 == s1*s1){
System.out.println("The trianle is a right angled triangle");
}
System.out.println("");
System.out.println("_____________________________________________________");

System.out.println("CHECK WHETHER THREE POINTS LIE ON A STRAIGHT LINE");
System.out.println("Enter the coordinates for 1st point x and y : ");
double x1 = SC.nextDouble();
double y1 = SC.nextDouble();
System.out.println("Enter the coordinates for 1st point x and y : ");
double x2 = SC.nextDouble();
double y2 = SC.nextDouble();
System.out.println("Enter the coordinates for 1st point x and y : ");
double x3 = SC.nextDouble();
double y3 = SC.nextDouble();
if((y2-y1)*(x3-x2) == (y3-y2)*(x2-x1)){
System.out.println("The points lie on the same line ");
}
else{
System.out.println("The points do not lie on the same line");
}
System.out.println("");
System.out.println("_____________________________________________________");

System.out.println("CONVERT THE NUMBER INTO AN ABSOLUTE VALUE WITHOUT USING Math.abs()");
System.out.println("Enter a number (negativve or positive): ");
int num = SC.nextInt();
if(num < 0){
num = num * (-1);
System.out.println("the absolute no is : "+num);
}
else if(num == 0){
System.out.println("The absolute number is 0");
}
else if(num > 0){
System.out.println("the absolute no is : "+num);
}
System.out.println("");
System.out.println("_____________________________________________________");

System.out.println("CHECK WHETHER THE POINT LIES IN THE FIRST, SECOND,");
System.out.println("THIRD OR FOURTH QUADRANT");
System.out.println("Enter the coordinates of the point x and y : ");
float X = SC.nextInt();
float Y = SC.nextInt();
if(X > 0 && Y > 0){
System.out.println("The Point lies in First Quadrant");
}
else if(X < 0 && Y > 0){
System.out.println("The Point lies in Second Quadrant");
}
else if(X < 0 && Y < 0){
System.out.println("The Point lies in Third Quadrant");
}
else if(X > 0 && Y < 0){
System.out.println("The Point lies in Fourth Quadrant");
}
System.out.println("");
System.out.println("_____________________________________________________");

System.out.println("CHECK IF THE POINT LIES IN X-AXIS, Y-AXIS OR ORIGIN");
System.out.println("Enter the coordinates of the point X and Y : ");
float x = SC.nextFloat();
float y = SC.nextFloat();
while(x!=0 && y!=0){
if(x == 0){
System.out.println("The point lies on the X-Axis");
}
else if(y == 0){
System.out.println("The point lies on the Y-Axis");
}}
if(x == 0 && y == 0){
System.out.println("The point lies on the X-Axis");
}
else{
System.out.println("The point lies between axes");
}
System.out.println("");
System.out.println("_____________________________________________________");

System.out.println("PRINT THE NO OF DAYS IN THE INPUT MONTH CONSIDERING LEAP YEAR");
System.out.println("Enter the month (1 to 12): ");
int mon = SC.nextInt();
System.out.println("now Enter the Year : ");
double year = SC.nextDouble();
int days = 0;

switch(mon) {
case 1: days = 31;
break;
case 2: 
if((year % 4) == 0 && (year % 100) == 0 || (year % 400) == 0){
days = 29;
}
else{
days = 28;
}
break;
case 3: days = 31;
break;
case 4: days = 30;
break;
case 5: days = 31;
break;
case 6: days = 30;
break;
case 7: days = 31;
break;
case 8: days = 31;
break;
case 9: days = 30;
break;
case 10: days = 31;
break;
case 11: days = 30;
break;
case 12: days = 31;
break;

default : 
System.out.println("Invalid input enter a number from 1 to 12");
break;
}
System.out.println("The no of days in the given month is "+ days);


}
}