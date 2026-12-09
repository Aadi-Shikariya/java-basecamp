import java.util.Arrays;
import java.util.Scanner;
public class palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String l=sc.nextLine();
        l=l.replace(" ","");
        StringBuilder sb=new StringBuilder(l);
        sb.reverse(); 
       

        if(l.equalsIgnoreCase(sb.toString()))
        {
            System.out.println("The string is a palindrome");
        }
        else
        {
            System.out.println("The string is not a palindrome");
        }
   

    }
}
