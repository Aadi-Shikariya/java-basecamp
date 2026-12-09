import java.util.Scanner;
import java.util.Arrays;
public class matrixSum{
    public static void main(String[] args) {
    final int size=3;
    int [][] arr=new int[size][size];
    int [][] abr=new int[size][size];
    Scanner inp=new Scanner(System.in);

    for(int i=0;i<size;i++)
    {
        for(int j=0;j<size;j++)
        {
            System.out.println("Enter Row: "+i+" and Column: "+j+" element: ");
            arr[i][j]=inp.nextInt();    

        }
    }
    System.out.println("The matrix is: ");
    for(int [] row : arr)
    {
        for(int x : row)
        {
            System.out.print(x+" ");
        }
        System.out.println();
    }



    for(int i=0;i<size;i++)
    {
        for(int j=0;j<size;j++)
        {
            System.out.println("Enter Row: "+i+" and Column: "+j+" element: ");
            abr[i][j]=inp.nextInt();    

        }
    }

       System.out.println("The matrix is: ");
    for(int [] row : abr)
    {
        for(int x : row)
        {
            System.out.print(x+" ");
        }
        System.out.println();
    }

int [][] acr=new int [size][size];
for(int i=0;i<size;i++)
{
    for(int j=0;j<size;j++)
    {
        acr[i][j]=arr[i][j]+abr[i][j];
    }
}
   System.out.println("The Final matrix is: ");
    for(int [] row : acr)
    {
        for(int x : row)
        {
            System.out.print(x+" ");
        }
        System.out.println();
    }
    }
}