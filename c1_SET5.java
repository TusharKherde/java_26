import java.util.*;
public class c1_SET5 {
public static void main(String[] args){
   Scanner SC = new Scanner(System.in);
System.out.println("SWAPPING OF TWO NUMBERS USING THIRD VARIABLE");
System.out.println("Enter 1st number :");
int a = SC.nextInt();
System.out.println("Enter 2nd number :");
int b = SC.nextInt();
System.out.println("The 1st no without swapping "+a);
System.out.println("The 2nd no without swapping "+b);
int temp = 0;
temp = a;
a = b;
b = temp;
System.out.println("The first no after swapping"+a);
System.out.println("The Second no after swapping"+b);
System.out.println("________________________________________________________");

System.out.println("SWAPPING OF TWO NUMBERS WITHOUT USING THIRD VARIABLE");
System.out.println("Enter 1st no :");
int j = SC.nextInt();
System.out.println("Enter 2nd no :");
int k = SC.nextInt();
System.out.println("The 1st no without swapping "+j);
System.out.println("The 2nd no without swapping "+k);
j = j+k;
k = j-k;
j = j-k;
System.out.println("1st no after swap :"+j);
System.out.println("2nd no after swap :"+k);
System.out.println("________________________________________________________");



System.out.println("Total mark of a student in 5 subjects");
System.out.println("Enter the marks in english :");
float eng = SC.nextFloat();
System.out.println("Enter the marks in Maths :");
float math = SC.nextFloat();
System.out.println("Enter the marks in science :");
float sci = SC.nextFloat();
System.out.println("Enter the marks in History :");
float his = SC.nextFloat();
System.out.println("Enter the marks in Hindi :");
float hin = SC.nextFloat();

float total = eng+math+sci+his+hin;
System.out.println("Total marks of a student in 5 subject is " + total);
float percentage = (total/250)*100;
System.out.println("Percentage of the student is " + percentage + "%");
float average = total/5;
System.out.println("Average marks of student is"+ average);
System.out.println("________________________________________________________");

System.out.println("CALCULATOR");
System.out.println("Enter a number");
float num1 = SC.nextInt();
System.out.println("Enter another number");
float num2 = SC.nextInt();

System.out.println(" ");
System.out.println("Addition :"+ (num1+num2));
System.out.println("Substraction :" +(num1-num2));
System.out.println("Multiplication :" +(num1*num2));
System.out.println("Division :" +(num1/num2));
System.out.println("________________________________________________________");



System.out.println("TOTAL COST OF MULTIPLE ITEMS");
System.out.println("Enter the no of items ");
int items = SC.nextInt();
int Total = 0;	
for(int i=0; i < items; i++){
System.out.println("Enter the price of the item :");
int item_price = SC.nextInt();
System.out.println("the entered price is "+item_price);
Total = Total+item_price;
}
System.out.println("Total price of "+items+" items is "+Total);
System.out.println("________________________________________________________");


System.out.println("DISTANCE, TIME AND SPEED");
System.out.println("Enter the distance in kilometer:");
float dist = SC.nextInt();
System.out.println("Enter the speed in km/hr:");
float speed = SC.nextInt();
float time = dist/speed ; 
System.out.println("Time in hours: "+ time);
System.out.println("________________________________________________________");

}
}