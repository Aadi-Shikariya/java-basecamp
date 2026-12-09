
public class strings
{


public static void main(String[] args)
{

String A="AadiShikariya";
System.out.println("My name is "+A+" and the length of this name string is "+A.length());

String[] parts =A.split(" ");
for(String a : parts)
{
    System.out.println(a);
}
A=A.toLowerCase();
System.out.println("My name is "+A+" and the length of this name string is "+A.length());

if(A.equalsIgnoreCase("Aadi Shikariya"))
{
    System.out.println("Yes, my name is Aadi Shikariya");
}
else
{
    System.out.println("No, my name is not Aadi Shikariya");


}


char[] letters=A.toCharArray();
for(char c : letters)
{
    System.out.println(c);
}


StringBuilder sb = new StringBuilder(A);

sb.delete(0,4);
String B=sb.reverse().toString();

System.out.println("The reverse of my name is: "+B);
String C=A+" lives in "+B;
System.out.println(C);

}
}