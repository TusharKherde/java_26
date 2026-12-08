import java.util.Scanner;
public class c1_SET3{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double p1,p2,p3;
        p1 = scanner.nextDouble();
        p2 = scanner.nextDouble();
        p3 = scanner.nextDouble();

        System.out.println("The purchase of three item is : "+ (p1+p2+p3));
        System.out.println("After the discount of 10% : "+ ((p1+p2+p3)*0.1));

        float CP = scanner.nextFloat();
        float SP = scanner.nextFloat();
        Float profit = SP - CP;
        float loss = CP - SP;
        System.out.println("Profit is : "+ profit);
        System.out.println("Loss is : "+ loss);
        System.out.println("Profit percentage is : "+ ((profit / CP) * 100));
        System.out.println("Loss percentage is : "+ ((loss / CP) * 100));

        float price = scanner.nextFloat();
        float rate = scanner.nextFloat();
        float time = scanner.nextFloat();
        float num = scanner.nextFloat();
        float SI = (price * rate * time) / 100;
        float CI = price * (float)Math.pow(1 + rate / 100, time);
        System.out.println("Simple Interest is : "+ SI);
        System.out.println("Compound Interest is : "+ CI);
        System.out.println("The Total price of the items including GST : "+ (p1+p2+p3+(p1+p2+p3)*0.18));

        System.out.println("enter the DA percentage :");
        float per_DA = scanner.nextFloat();
        System.out.println("enter the HRA percentage :");
        float per_HRA = scanner.nextFloat();
        System.out.println("enter the basic salary :");
        float basic = scanner.nextFloat();
        float DA = per_DA * basic;
        float HRA = per_HRA * basic;
        float gross_salary = basic + DA + HRA;
        System.out.println("The gross salary is : "+ gross_salary);
        double EPF = 0.12 * gross_salary;
        double ESIC = 0.0475 * gross_salary;
        double pt = 200;
        double TDS = 0.1 * gross_salary;
        double gst = 0.18 * gross_salary;
        System.out.println("The EPF is : "+ EPF);
        System.out.println("The ESIC is : "+ ESIC);
        System.out.println("The PT is : "+ pt);
        System.out.println("The TDS is : "+ TDS);
        System.out.println("The total salary after deduction is : "+ (gross_salary - EPF - ESIC - pt - TDS));
    }
}