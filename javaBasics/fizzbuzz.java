import java.util.Scanner;
public class fizzbuzz{
public static void main(String[] args) {

Scanner in = new Scanner(System.in);

System.out.print("Enter a number: ");
int n = in.nextInt();
/*

System.out.println("Enter a character: ");
char c = in.next().charAt(0);
System.out.println("Enter a string: ");
String s = in.next();
*/

for(int i=1;i<=n;i++)
{
if(i%3==0 && i%5==0)
{
    System.out.println("FizzBuzz");
}
else if(i%3 == 0)
{
    System.out.println("Fizz");

}
else if (i%5 ==0)
{
    System.out.println("Buzz");
}
else
{
    System.out.println(i);
}


}
/*
System.out.println("Character entered: " + c);
System.out.println("String entered: " + s);

*/

}
}