import java.util.Scanner;
public class GCD{


public static int gcd1(int a, int b)
{
if(a>b)
{
    return gcd2(a,b);

}
else{
    return gcd2(b,a);
}

}
public static int gcd2(int a, int b)
{
if(b==0)
{
    return a;
}
else{
   return gcd2(b,a%b);
}

}
public static void main(String[] args)
{
    Scanner in = new Scanner(System.in);
System.out.println("Enter num1: ");
int num1=in.nextInt();
System.out.println("Enter num2: ");
int num2=in.nextInt();

    System.out.println("Result: "+gcd1(num1,num2));
}




}