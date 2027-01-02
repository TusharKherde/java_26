import java.util.*;

public class c3_SET4{

public class Armstrong{

public static void check(int a){
int num = a;
int IN = a;
int count = 0;// for counting the digit
while(num > 0){
count++;
num = num / 10;// removing the number after the counting of iteration
}
double total = 0;
while(IN != 0){
int last = a%10;
double sum = Math.pow(last, count);
total  = total + sum;
IN = IN / 10;
}
if(total == a){
System.out.println("It is an armstrong number");
}
else{
System.out.println("It is not an armstrong number");
}
}

public static void print(int A){
System.out.println("The armstrrong numbers will be : ");
for (int i=0; i<=A; i++){
int Count = 0;// for counting the digit
int Num = i;
int I = i;
while(Num > 0){
Count++;
Num = Num / 10;// removing the number after the counting of iteration
}
double Total = 0;
while(I != 0){
int Last = I%10;
double Sum = Math.pow(Last, Count);
Total  = Total + Sum;
I = I / 10;
}
if(Total == i){
System.out.print(i+" ");
}
}
}


}

public static void main(String[] args){
Scanner SC = new Scanner(System.in);

System.out.println(" ");
System.out.println("_______________________________ ");
System.out.println("CHECK THE ARMSTRONG NUMBER");
System.out.println("_______________________________");
System.out.println(" ");
System.out.println("Enter the number : ");// take input from user
int in = SC.nextInt();
Armstrong.check(in);

System.out.println(" ");
System.out.println("__________________________________________");
System.out.println("PRINT THE ARMSTRONG NUMBER FROM 1 TO N");
System.out.println("__________________________________________");
System.out.println(" ");
System.out.println("Enter the number (limit) : ");// take input from user
int In = SC.nextInt();
Armstrong.print(In);

}
}