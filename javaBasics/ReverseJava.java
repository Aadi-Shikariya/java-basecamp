import java.util.Scanner;
public class ReverseJava{

public static void main(String[] args) {
    
Scanner p= new Scanner(System.in);

System.out.println("Enter a string: ");
String line=p.nextLine();

//To reverse string using sb
StringBuilder A = new StringBuilder(line);
String B = A.reverse().toString();
System.out.println("Reversed string is: "+B);


}

}