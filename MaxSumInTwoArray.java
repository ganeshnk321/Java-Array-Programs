import java.util.*;
class MaxSumInTwoArray 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of the array 1:");
		int arr[]=new int[sc.nextInt()];
		System.out.println("Enter the size of the array 2:");
		int brr[]=new int[sc.nextInt()];
		System.out.println("Enter the array 1 elements..");
		for(int i=0;i<=arr.length-1;i++)
			arr[i]=sc.nextInt();
		System.out.println("Enter the array 2 elements..");
		for(int i=0;i<=arr.length-1;i++)
			brr[i]=sc.nextInt();
		int sum=0;
		int maxsum=0;
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr.length;j++)
			{
				sum=arr[i]+brr[j];
				if(sum>maxsum)
					maxsum=sum;
			}
		}
		System.out.println(maxsum);
	}
}
