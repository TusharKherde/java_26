import java.util.*;
public class c2_SET3{
public static void main(String[] args){
Scanner SC = new Scanner(System.in);

System.out.println("CHECK IF THE INPUT CHARACTER IS AN UPPERCASE");
System.out.println("Enter any character : ");
char in = SC.next().charAt(0);
if(Character.isUpperCase(in)){
System.out.println("The input character is an Uppercase");
}
else if(Character.isLowerCase(in)){
System.out.println("The input character is a Lowercase");
}
else if(Character.isDigit(in)){
System.out.println("The input character is a digit");
}
else if(!Character.isLetterOrDigit(in) && !Character.isWhitespace(in)){
System.out.println("The input character is a Special Symbol");
}
System.out.println("");
System.out.println("_________________________________________________________________");






}
}