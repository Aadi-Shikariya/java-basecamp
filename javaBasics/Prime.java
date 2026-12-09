import java.util.Scanner;

public class Prime{


    public static boolean isPrime(int n)
    {
        if(n<=0)
        {
            return false;
        }
        if (n==1 || n==2)
        {
            return true;
        }
        

    if(n%2==0)
    {
      return false;
    }

int root= (int) Math.sqrt(n);

    int i=3;
    while(i<=root)
    {
     if(n%i==0)
     {
        return false;
     }

     i=i+2;
    }
    return true;
    }

public static void main(String[] args)
{

    boolean flag=true;
Scanner in = new Scanner(System.in);

System.out.println("Enter a number to check if its prime.");
int num=in.nextInt();
if(num>=0)
System.out.println("Result: "+isPrime(num));

}
}