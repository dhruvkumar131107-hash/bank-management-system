import java.util.Scanner;

public class ArrayO
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int array[]={10,20,30,30,40,50,60,70};

        // print full array using enhance for loop
        for(int a : array)
        {
            System.out.print(a+",");
        }
        System.out.println("Array length :"+array.length);

        int sum=0;
        for(int i=0;i<array.length;i++)
        {
            sum=sum+array[i];
        }
        System.out.println("sum of all elements :"+sum);
        double avrage=sum/array.length;
        System.out.println("Avarage :"+avrage);
        int max=array[0];
        int min=array[0];
        for(int i=0;i<array.length;i++)
        {
            if(array[i]>max)
            {
                max=array[i];
            }
        }
        for(int i=0;i<array.length;i++)
        {
            if(array[i]<min)
            {
                min=array[i];
            }
        }
        System.out.println("largest element :"+max);
        System.out.println("Smallest element :"+min);

        System.out.println("Reverse array :");
        for(int i=array.length-1;i>=0;i--)
        {
            System.out.print(array[i]+",");
        }
        System.out.println();
        for(int i=0;i<array.length;i++)
        {
            int count=1;
            for(int j=i+1;j<array.length;j++)
            {
                if(array[i]==array[j])
                {
                    count++;
                }
            }
            if(count>1)
            {
                System.out.println("Duplicate element :"+array[i]);
            }
        }
        System.out.println("\n Accending order sorting :");// low to high

        for(int i=0;i<array.length-1;i++)
        {
            for(int j=i+1;j<array.length;j++)
            {
                if(array[i]>array[j])   // try to swap small number is first
                {
                    // swap logic
                    int temp=array[i];
                    array[i]=array[j];
                    array[j]=temp;
                }
            }
        }
        for(int x : array)
        {
            System.out.print(x+" < ");
        }
        System.out.println("\n Dccending order sorting :");// low to high
        for(int i=0;i<array.length-1;i++)
        {
            for(int j=i+1;j<array.length;j++)
            {
                if(array[i]<array[j])   // try to swap small number is first
                {
                    // swap logic
                    int temp=array[i];
                    array[i]=array[j];
                    array[j]=temp;
                }
            }
        }
        for(int y : array)
        {
            System.out.print(y+" > ");
        }
        System.out.println("\n------------------------------------------------------------------------------------------");
        int b[]={10,20,30,40,50,60};
        System.out.print("Enter element that you want to search in this array :");
        int find=sc.nextInt();
        boolean found=false;
        for(int i=0;i<b.length;i++)
        {
            if(b[i]==find)
            {
                System.out.println("element found ! at index "+i);
                found=true;
                break;
            }
        }
        if(found==false)
        {
            System.out.println("Not found !");
        }
        int sarvalo=0;
        for(int i=0;i<array.length;i++)
        {
            for(int j=0;j<b.length;j++)
            {
                sarvalo=array[i]+b[j];
            }
        }
        System.out.println("sum of array : array and b ="+sarvalo);
    }
}
