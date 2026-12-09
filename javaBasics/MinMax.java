import java.util.Scanner;
public class MinMax{


public static void main(String[] args) {

Scanner hi=new Scanner(System.in);
System.out.println("Enter the size of the array: ");
int count=hi.nextInt();
int [] arr=new int [count];
System.out.println("Enter the elements of the array: ");
for(int i=0;i<count;i++)
{
    arr[i]=hi.nextInt();
}
int min=arr[0];
int max=arr[0];
for(int i=0;i<count;i++)
{
if(arr[i]>max)
{
    max=arr[i];
}
if(arr[i]<min)
{
    min=arr[i];
}


}
System.out.println("Maximum element in the array is: "+max);
System.out.println("Minimum element in the array is: "+min);


}



}