import java.util.*;
class c1_SET1{
    public static void main(String []args){
        System.out.println("BASIC PROGRAMMING AND MATHEMATICAL LOGIC");
        System.out.println("________________________________________");
        System.out.println("SET-1");

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number :");
        int A = sc.nextInt();
        System.out.println("Enter a number :");
        int B = sc.nextInt();
        System.out.println("________________________________________");

        System.out.println("Addition : "+ (A+B));
        System.out.println("Subtraction : "+ (A-B));
        System.out.println("Multiplication : "+ (A*B));
        System.out.println("Division : "+ (A/B));
        System.out.println("________________________________________");

        int a=1,b=2,c=3,d=4,e=5;
        float avg = (a+b+c+d+e)/5;
        System.out.println("Average of 5 numbers : "+avg);
        System.out.println("________________________________________");

        int S = 5;
        System.out.println("Square of two number "+(S*S));
        System.out.println("Square of two number "+(S*S*S));
        System.out.println("________________________________________");

        System.out.println("enter the radius :");
        float R = sc.nextFloat();
        System.out.println("Circumference of the circle : "+ (2*3.14*R));
        System.out.println("Area of the circle : "+ (3.14*(R*R)));
        System.out.println("________________________________________");

        System.out.println("Enter a side :");
        int side = sc.nextInt();
        System.out.println("Perimeter of the square : "+ (4*side));
        System.out.println("Area of the square : "+ (side*side));
        System.out.println("________________________________________");

        System.out.println("Enter the length :");
        Float len = sc.nextFloat();
        System.out.println("Enter the breadth :");
        Float bre = sc.nextFloat();
        System.out.println("Perimeter of the rectangle : "+ (2*(len+bre)));
        System.out.println("Area of the rectangle : "+ (len*bre));
        System.out.println("________________________________________");

        System.out.println("Enter the base :");
        Float base = sc.nextFloat();
        System.out.println("Enter the height :");
        Float height = sc.nextFloat();
        System.out.println("Area of the triangle : "+ (0.5*base*height));
        System.out.println("Area of Right angled triangle : "+ (0.5*base*height));
        System.out.println("________________________________________");

        System.out.println("Enter the Edge :");
        Float edge = sc.nextFloat();
        System.out.println("Volume of the cube : "+ (edge*edge*edge));
        System.out.println("________________________________________");

        sc.close();
    }
}