import java.util.Scanner;


public class Calculator
{
    public static void main(String[] args)
{
Scanner I=new Scanner(System.in);
System.out.println("Enter number 1: ");
double v1= I.nextDouble();
System.out.println("Enter number 2: ");
double v2= I.nextDouble();
System.out.println("Numbers: ");
System.out.println(v1+"\n"+v2);

System.out.println("Enter a choice: ");
System.out.println("1: Add");
System.out.println("2:Sub");
System.out.println("3: Mul");
System.out.println("4: Div");

char choice;

boolean flag=false;
while(!flag)
{
    
    choice=I.next().charAt(0);

switch (choice)
{
case '1': System.out.println(v1+v2);
            break;
case '2': System.out.println(v1-v2);
            break;
case '3': System.out.println(v1*v2);
            break;
case '4': 
        if(v2!=0)
        {
            System.out.println(v1/v2);
        }
        else
        {
            System.out.println("Divide by zero error.");
        }
        break;
case '5':
    flag=true;
    break;
default: System.out.println("Invalid choice.\nTry again!");
            break;
}
}
}
}