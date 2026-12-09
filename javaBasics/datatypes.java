public class datatypes{



static int square (int a)
{
    int temp =a*a;
    return temp;
}
static double square (double x)
{
return x*x;

}






public static void main(String[] args)
{
int  a=10,b=3;
boolean state=true;
final double pi=3.14;
char ch = 'A';
String str = "Aadi";

System.out.println("A in float is:"+(float)a);;

System.out.println("The opposite value of state is: "+ !state);
System.out.println("The value of a/b is: "+((double) a / b)+" isnt it?");

System.out.println("The value of a/7 + b/8 is "+((((double) a/7)+((double)b/8))) );

System.out.println("My name is rightfully: "+str.charAt(1)+str.charAt(2)+str.charAt(3));





if(state)
{
    System.out.println("State is true using an if condition.");
}
else
{
    System.out.println("State is false using an if condition.");
}
double i=1;
//Use while loop to print squares  from 0 to 15

while(i<=15)
{
    System.out.println("The value of i is: "+square(i++));
}

}
}