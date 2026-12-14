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


}
}