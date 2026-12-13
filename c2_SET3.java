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

System.out.println("CONNVERT AN INPUT CHARACTER TO UPPERCASE");
System.out.println("Enter any character :");
char ch = SC.next().charAt(0);
if(Character.isUpperCase(ch)){
System.out.println("The input character is already uppercase");
}
else if(Character.isLowerCase(ch)){
ch = Character.toUpperCase(ch);
System.out.println("The Character is converted Successfully");
System.out.println("Result : "+ch);
}
System.out.println("");
System.out.println("_________________________________________________________________");

System.out.println("CONNVERT AN INPUT CHARACTER TO LOWERCASE");
System.out.println("Enter any character :");
char Low = SC.next().charAt(0);
if(Character.isLowerCase(Low)){
System.out.println("The input character is already Lowercase");
}
else if(Character.isLowerCase(Low)){
Low = Character.toUpperCase(Low);
System.out.println("The Character is converted Successfully");
System.out.println("Result : "+Low);
}
System.out.println("");
System.out.println("_________________________________________________________________");

System.out.println("CHECK WHETER A CHARCTER IS A VOWEL OR CONSONANT");
System.out.println("Enter the Alphabet : ");
char alph = SC.next().charAt(0);
if(!Character.isLetter(alph)){
System.out.println(alph + " is NOT a letter (it is a digit or special symbol).");
}
else if("aeiou".indexOf(alph) != -1){
System.out.println("The input is a Vowel");
}
else{
System.out.println("The input is a Consonant");
}
System.out.println("");
System.out.println("_________________________________________________________________");

System.out.println("FIND THE ASCII VALUE OF THE INPUT");
System.out.println("Enter any value : ");
char val = SC.next().charAt(0);
int ASCII = val;
System.out.println("The ASCII value of "+val+" is - "+ASCII);
System.out.println("");
System.out.println("_________________________________________________________________");

System.out.println("CHECK IF THE INPUT CHARACTER IS AN ALPHABET");
System.out.println("Enter any character : ");
char IN = SC.next().charAt(0);
if(Character.isLetter(in)){
System.out.println("The input character is an Alphabet");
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