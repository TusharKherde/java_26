import java.util.*;
public class c2_SET5{
public static void main(String[] args){

Scanner SC = new Scanner(System.in);
System.out.println("______________");
System.out.println("GRADING SYSTEM");
System.out.println("______________");
System.out.println("");
System.out.println("Enter Your Marks out of 500 : ");
double marks = SC.nextInt();
double percentage = (marks/500)*100;
if(percentage >=35 && percentage <= 50){
System.out.println("You got "+percentage+" % with a grade D");
}
else if(percentage >=51 && percentage <= 70){
System.out.println("You got "+percentage+" % with a grade C");
}
else if(percentage >=71 && percentage <= 85){
System.out.println("You got "+percentage+" % with a grade B");
}
else if(percentage >=86 && percentage <= 100){
System.out.println("You got "+percentage+" % with a grade A");
}
else{
System.out.println("You got "+percentage+" %");
System.out.println("The student is Failed");
}




}
}