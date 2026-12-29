import java.util.*;
public class c3_SET3{
public static void main(String[] args){
Scanner SC = new Scanner(System.in);

System.out.println("");
System.out.println("____________________________________");
System.out.println("THE GIVEN NUMBER IS PRIME");
System.out.println("____________________________________");
System.out.println("");
System.out.println("Enter the number : ");
int n1 = SC.nextInt();
int count = 0;
for(int i=2; i*i<=n1; i++){
if((n1%i) == 0){
count++;
break;
}
}
if(count == 0){
System.out.println("The given number "+n1+" is Prime");
}
else{
System.out.println("The given number is not prime");
}

System.out.println("");
System.out.println("_______________________________________________________");
System.out.println("PRINT & CALCULATE THE TOTAL PRIME NUMBER FROM 1 TO N");
System.out.println("_______________________________________________________");
System.out.println("");
System.out.println("Enter the limit (N) : ");
int n2 = SC.nextInt();
int Count = 0;
for(int i=2; i<=n2; i++){
int flag = 0;
for(int j=2;j*j<=i; j++){
if((i%j) == 0){
flag=1;
break;
}
}
if(flag == 0){
Count++;
System.out.println(i);
}
}
System.out.println("the Total prime numbers are "+Count);

System.out.println("");
System.out.println("_______________________________________________________");
System.out.println("SUM OF THE PRIME NUMBER FROM 1 TO N");
System.out.println("_______________________________________________________");
System.out.println("");
System.out.println("Enter the limit (N) : ");
int n3 = SC.nextInt();
int COUNT = 0;
int total = 0;
for(int i=2; i<=n3; i++){
int Flag = 0;
for(int j=2;j*j<=i; j++){
if((i%j) == 0){
Flag=1;
break;
}
}
if(Flag == 0){
COUNT++;
total = total+i;
}
}
System.out.println("the Total prime numbers are "+COUNT+" and total is "+total);

System.out.println("");
System.out.println("_______________________________________________________");
System.out.println("FIND HCF / GDC OF TWO NUMBERS");
System.out.println("_______________________________________________________");
System.out.println("");
System.out.println("Enter the two numbers for HCF : ");
int N1 = SC.nextInt();
int N2 = SC.nextInt();
int div = 0;
while(N2 != 0){
div = N1%N2;
N1 = N2;
N2 = div; 
}
System.out.println("The HCF is : "+N1);

System.out.println("");
System.out.println("_______________________________________________________");
System.out.println("FIND LCM OF TWO NUMBERS");
System.out.println("_______________________________________________________");
System.out.println("");
System.out.println("Enter the two numbers : ");
int a = SC.nextInt();
int b = SC.nextInt();
int num1 = a;
int num2 = b;
int D = 0;
while(b != 0){
D = a%b;
a = b;
b = D; 
}
int gcd = a;
int lcm = (num1/gcd)*num2;
System.out.println("The lcm will be "+lcm);

System.out.println("");
System.out.println("_______________________________________________________");
System.out.println("CHECK WHETHER TWO NUMBERS ARE CO-PRIME");
System.out.println("_______________________________________________________");
System.out.println("");
System.out.println("Enter the two numbers : ");
int N3 = SC.nextInt();
int N4 = SC.nextInt();
int Div = 0;
while(N2 != 0){
Div = N3%N4;
N3 = N4;
N4 = Div; 
}
if (N3 == 1){
System.out.println("The num "+N3+" and num " +N4+ " are co prime");
}
else{
System.out.println("The num "+N3+" and num " +N4+ " are not co prime");
}

System.out.println("");
System.out.println("___________________________________");
System.out.println("PRINTS FACTORS OF A GIVEN NUMBER");
System.out.println("___________________________________");
System.out.println("");
System.out.println("Enter the numbers : ");
int N = SC.nextInt();
for(int i=1; i<=N; i++){
if((N % i) == 0){
System.out.print(i+" ");
}
}

System.out.println("");
System.out.println("_________________________________________");
System.out.println("COUNT & ADD FACTORS OF A GIVEN NUMBER");
System.out.println("_________________________________________");
System.out.println("");
System.out.println("Enter the numbers : ");
int Num = SC.nextInt();
int COU = 0;
int val = 0;
for(int i=1; i<=Num; i++){
if((Num % i) == 0){
System.out.print(i+" ");
val = val + i;
COU++;
}
}
System.out.println("Total no of factors are : "+COU);
System.out.println("Total of factors is : "+val);


}
}
