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


System.out.println("___________________________");
System.out.println("ELECTRICITY BILL CALCULATOR");
System.out.println("___________________________");
System.out.println("Slab Rates applied are :");
System.out.println("o-100 units     - ₹3.96/unit");
System.out.println("101-300 units   - ₹10.80/unit");
System.out.println("301-500 units   - ₹15.03/unit");
System.out.println("Above 500 units - ₹17.53/unit");
System.out.println("");
System.out.println("Enter the units used : ");
double unit_usr = SC.nextInt();
double unit1 = 3.96;
double unit2 = 10.80;
double unit3 = 15.03;
double unit4 = 17.53;
double total = unit_usr * unit1;
if(unit_usr <= 100){
System.out.println("The electricity bill will be ₹"+total);
}
else if (unit_usr >= 101 && unit_usr <= 300){
double ex_unit = unit_usr - 100;
double ex_rps = ex_unit * unit2;
total = total + ex_rps;
System.out.println("The electricity bill will be ₹"+total);
}
else if (unit_usr >= 301 && unit_usr <= 500){
double ex_unit1 = unit_usr - 100;
double ex_rps1 = ex_unit1 * unit3;
total = total + ex_rps1;
System.out.println("The electricity bill will be ₹"+total);
}
else if (unit_usr >= 501){
double ex_unit2 = unit_usr - 100;
double ex_rps2 = ex_unit2 * unit4;
total = total + ex_rps2;
System.out.println("The electricity bill will be ₹"+total);
}


System.out.println("___________________________");
System.out.println("ATM WITHDRAWL WITH BANK BALANCE CHECKING");;
System.out.println("___________________________");
System.out.println("");
System.out.println("would you like to");
System.out.println("1. Check Bank balance");
System.out.println("2. Deposit Money");
System.out.println("3. Withdraw Money");
System.out.println("");
System.out.println("Enter your choice : ");
int choice = SC.nextInt();
double balance = 1000;
double deposit = 0;
double withdraw = 0;
switch(choice){
case 1 : 
System.out.println("You have "+balance+" rs in your account");
break;
case 2 : 
System.out.println("Enter the amount to be deposited : ");
double amt = SC.nextDouble();
deposit = balance + amt;
System.out.println("You account has "+deposit+ " rs in your account");
break;
case 3 :
System.out.println("Enter the amount of withdrawl : ");
double with = SC.nextDouble();
withdraw = deposit - with;
System.out.println("Your account has "+withdraw+" rs in your account");
break;
}

System.out.println("___________________________");
System.out.println("PREDEFINED LOGIN SYSTEM");
System.out.println("___________________________");
System.out.println("");
String username = "tusharkherde";
int pass = 1234;
System.out.println("User name : ");
String input_user = SC.next();
System.out.println("Password : ");
int input_pass = SC.nextInt();
if (input_user.equals(username)){
if (input_pass == pass){
System.out.println("Logged in Successfully");
}
else{
System.out.println("Invalid password");
}
}
else{
System.out.println("Invalid Credentials");
}
System.out.println("______________________________");
System.out.println("INCOME TAX BASED ON TAX SLAB");
System.out.println("______________________________");
System.out.println("");
System.out.println("Income slabs states to have income above");
System.out.println("rs 4,00,000 for tax to be applied");
System.out.println("");
System.out.println("Enter your income : ");
double income = SC.nextDouble();
double tax = 0;
if(income <= 400000){
System.out.println("No Tax Applied");
}
else if(income <= 800000){
System.out.println("5% tax applied");
tax = 0.05*income;
System.out.println("Your tax will be rs"+tax);
}
else if(income <= 1200000){
System.out.println("10% tax applied");
tax = 0.1*income;
System.out.println("Your tax will be rs"+tax);
}
else if(income <= 1600000){
System.out.println("15% tax applied");
tax = 0.15*income;
System.out.println("Your tax will be rs"+tax);
}
else if(income <= 2000000){
System.out.println("20% tax applied");
tax = 0.20*income;
System.out.println("Your tax will be rs"+tax);
}
else if(income <= 2400000){
System.out.println("25% tax applied");
tax = 0.25*income;
System.out.println("Your tax will be rs"+tax);
}
else if(income > 2400000){
System.out.println("30% tax applied");
tax = 0.30*income;
System.out.println("Your tax will be rs"+tax);
}

System.out.println("______________________________");
System.out.println("DISCOUNT SYSTEM");
System.out.println("______________________________");
System.out.println("");
System.out.println("Enter your total shopping amount : ");
double amount = SC.nextDouble();
double discount = 0;
if (amount < 1000){
System.out.println ("No discount apply");
}
else if (amount < 2500){
discount = 0.03*amount;
System.out.println ("Your amount after 3% discount will be rs"+discount);
}
else if (amount < 5000){
discount = 0.05*amount;
System.out.println ("Your amount after 3% discount will be rs"+discount);
}
else if (amount < 10000){
discount = 0.07*amount;
System.out.println ("Your amount after 3% discount will be rs"+discount);
}
else if (amount > 10000){
discount = 0.1*amount;
System.out.println ("Your amount after 3% discount will be rs"+discount);
}

System.out.println("______________________________");
System.out.println("EMPLOYEE BONUS CALCULATOR");
System.out.println("______________________________");
System.out.println("");
System.out.println("Note : Bonus is only applied only after 2 or more years of experience");
System.out.println("Enter your salary : ");
double salary = SC.nextDouble();
System.out.println("Enter the experience you have in years : ");
double exp = SC.nextDouble();
double bonus = 0;
if (exp < 2){
System.out.println("NO bonus applied");
}
else if (exp < 5){
bonus = 0.05*salary;
System.out.println("5% bonus applied");
System.out.println("bonus : "+bonus);
}
else if (exp < 7){
bonus = 0.07*salary;
System.out.println("7% bonus applied");
System.out.println("bonus : "+bonus);
}
else if (exp < 10){
bonus = 0.10*salary;
System.out.println("10% bonus applied");
System.out.println("bonus : "+bonus);
}

System.out.println("______________________________");
System.out.println("BASIC CALCULATOR");
System.out.println("______________________________");
System.out.println("");
System.out.println("1. Addition");
System.out.println("2. Subtraction");
System.out.println("3. multiplication");
System.out.println("4. Division");
System.out.println("enter two numbers");
int num1 = SC.nextInt();
int num2 = SC.nextInt();
int all = 0;
System.out.println("Enter a number to choose operation (1 to 4) : ");
int in = SC.nextInt();
switch(in){
case 1 : all = num1 + num2;
System.out.println("Addition : "+all);
break;
case 2 : all = num1 - num2;
System.out.println("Subtraction : "+all);
break;
case 3 : all = num1 * num2;
System.out.println("Multiplication : "+all);
break;
case 4 : all = num1 / num2;
System.out.println("Division : "+all);
break;
default: System.out.println("Invalid input. please re-enter the number correctly");
break;
}

SC.nextLine();

System.out.println("__________________________________");
System.out.println("IDENTIFY SEASON BASED ON THE MONTH");
System.out.println("__________________________________");
System.out.println("");
System.out.println("Enter the month:");

String month = SC.next();

System.out.println("You entered: " + month);

String season = switch(month.toLowerCase()) {
    case "march", "april", "may" -> "Summer";
    case "june", "july", "august", "september" -> "Monsoon";
    case "october", "november" -> "Post-Monsoon (Autumn)";
    case "december", "january", "february" -> "Winter";
    default -> "Invalid month";
};

System.out.println("Season: " + season);

System.out.println("__________________________________");
System.out.println("MENU DRIVEN RESTAURENT BILLING SYSTEM");
System.out.println("__________________________________");
System.out.println("");
System.out.println(" =====  Menu  =====");
System.out.println("no  name of item    price");
System.out.println("1	Veg Sandwich	60");
System.out.println("2	Cheese Pizza	120");
System.out.println("3	Veg Burger	80");
System.out.println("4	French Fries	70");
System.out.println("5	Cold Coffee	90");
System.out.println("__________________________________");
System.out.println("how many items are you ordering : ");
int N = SC.nextInt();
int j = 1;
int TOT = 0;
for (int i=0; i<N; i++){
System.out.println("Enter your order number : ");
int ord_j = SC.nextInt();
j = switch(ord_j){
case 1 -> 60;
case 2 -> 120;
case 3 -> 80;
case 4 -> 70;
case 5 -> 90;
default -> 0;
};
TOT = TOT + j;
}
System.out.println("your total bill will be "+ TOT);




}
}