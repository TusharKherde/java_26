import java.util.*;

public class c3_SET4{

public class Armstrong{

public static void check(){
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

public static void main(String[] args){
Scanner SC = new Scanner(System.in);

Armstrong.check();

System.out.println(" ");
System.out.println("__________________________________________");
System.out.println("PRINT THE ARMSTRONG NUMBER FROM 1 TO N");
System.out.println("__________________________________________");
System.out.println(" ");
System.out.println("Enter the number (limit) : ");// take input from user
int In = SC.nextInt();
int Count = 0;// for counting the digit
for (int i=0; i<=In; i++){
int Num = i;
while(Num > 0){
Count++;
Num = Num / 10;// removing the number after the counting of iteration
}
double Total = 0;
while(Num != 0){
int Last = Num%10;
double Sum = Math.pow(Last, Count);
Total  = Total + Sum;
Num = Num / 10;
}
System.out.println("The Armstrong number will be : ");
if(Total == Num){
System.out.print(Num+" ");
}
}

}
}