import java.util.Scanner;
public class Vowels {
    public static void main(String[] args) {
       Scanner in = new Scanner(System.in);
        String l=in.nextLine();
        int vowels=0;
        int consonants=0;
        int letters=0;
        l=l.toLowerCase();
        for(int i=0;i<l.length();i++)
        {
            char ch=l.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
            {
                vowels++;
                letters++;
            }
            else if (ch >='a' && ch <='z')
            {
                consonants++;
                letters++;
            }

        }
        System.out.println("No. of vowels: "+vowels);
        System.out.println("No. of consonants: "+consonants);
        System.out.println("No. of letters: "+letters);

    }
}