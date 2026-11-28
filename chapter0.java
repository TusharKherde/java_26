import java.util.*;
class chapter0{
    public static void main(String []args){
        System.out.println("BASICS OF JAVA CODING");
        System.out.println("---------------------");
        System.out.println("");
        System.out.println("");
        System.out.println("Input two numbers");
        Scanner sc = new Scanner(System.in);
        System.out.println("enter 1st no:");
        int A = sc.nextInt();
        System.out.println("enter 2nd no:");
        int B = sc.nextInt();

        System.out.println("Enter a string :");
        String S1 = sc.next();
        System.out.println("Enter another string :");
        String S2 = sc.next();

        
        System.out.println("");
        System.out.println("");
        System.out.println("Basic Operator Operations");
        System.out.println("-------------------------");
        System.out.println("Addition"+(A+B));
        System.out.println("Substraction"+(A-B));
        System.out.println("Multiplication"+(A*B));
        System.out.println("Division"+(A/B));
        System.out.println("Modulus"+(A%B));
        System.out.println("Equal is "+(A == B));
        System.out.println("Not-Equal is "+(A != B));
        System.out.println("A Greater than B is "+(A > B));
        System.out.println("A Less than B is "+(A < B));
        System.out.println("A Less than equal to B is "+(A <= B));
        System.out.println("A greater than equal to B is "+(A >= B));
        System.out.println("Bitwise AND is "+(A & B));
        System.out.println("Bitwise OR is "+(A | B));
        System.out.println("Bitwise XOR is "+(A ^ B));
        System.out.println("Bitwise Complement is "+(A ~ B));
        System.out.println("Left shift is "+(A << B));
        System.out.println("Right shift is "+(A >> B));
        System.out.println("Unsighted Right shift is "+(A >>> B));
        System.out.println("UNsighted Left shift is "+(A <<< B));

        System.out.println("Bitwise Operator Operations");
        System.out.println("---------------------------");

        int a=10,b=20,c;
        c = a + b + a++ + b++ + ++a + ++b;

        System.out.println("a = "+a);
        System.out.println("b = "+b);
        System.out.println("c = "+c);

        int i = 0;
        i = i++ - --i + i++ - ++i + i + i++ ;
        System.out.println("i = "+i);   

        boolean X = true;
        X++;
        System.out.println(X);

        int j=10,k=20,l=30,m=40++;
        system.out.println(j-- + k-- + l-- - j-- - k-- - l--);
        system.out.println(--(j++));
        system.out.println(m);

        int ch = 'A';
        System.out.println(ch);

    }
}