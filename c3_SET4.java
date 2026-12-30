import java.util.*;

public class c3_SET4{

public static void main(String[] args){
Scanner SC = new Scanner(System.in);

System.out.println(" ");
System.out.println("_______________________________ ");
System.out.println("CHECK THE ARMSTRONG NUMBER");
System.out.println("_______________________________");
System.out.println(" ");
System.out.println("Enter the number : ");// take input from user
int in = SC.nextInt();
int a = in;
int num = a;
int count = 0;// for counting the digit
while(num > 0){
count++;
num = num / 10;// removing the number after the counting of iteration
}
double total = 0;
while(in != 0){
int last = in%10;
double sum = Math.pow(last, count);
total  = total + sum;
in = in / 10;
}
if(total == a){
System.out.println("It is an armstrong number");
}
else{
System.out.println("It is not an armstrong number");
}

}
}