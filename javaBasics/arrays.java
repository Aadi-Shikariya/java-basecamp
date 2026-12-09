import java.util.Arrays;

public class arrays
{




public static void main(String[] args)
{

float [] nums={3.4f,1.2f,0,5,2};
int [] zer=new int[5];

for(float x : nums)
{
    System.out.println((int) x);
}
Arrays.sort(nums);
System.out.println("After sorting..");
for(float x : nums)
{
    System.out.println((int) x);
}


for(int i=0 ; i<zer.length ; i++)
{
    zer[i]=zer[i]+10;
   
}
System.out.print(Arrays.toString(zer));


System.out.println("\nLength of nums is: " + nums.length);

}

}