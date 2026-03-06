import java.util.Scanner;
class LargestElementInArray 
{
	public static void main(String [] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size:");
		int size=sc.nextInt();
		int arr[]=new int[size];
		System.out.println("Enter the elements");
		for(int i=0;i<=arr.length-1;i++)
			arr[i]=sc.nextInt();
		int large=arr[0];
		for(int i=0;i<=arr.length-1;i++)
		{
			if(arr[i]>large)
			large=arr[i];
		}
		System.out.println(large);
	}
}
