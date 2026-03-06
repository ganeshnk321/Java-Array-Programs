import java.util.*;
class MaxDifBtwnTwoElem
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of the array 1:");
		int arr[]=new int[sc.nextInt()];
		System.out.println("Enter the array 1 elements..");
		for(int i=0;i<=arr.length-1;i++)
			arr[i]=sc.nextInt();
		int diff;
		int maxdiff=0;
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr.length;j++)
			{
				diff=arr[i]-arr[j];
				if(diff>maxdiff)
					maxdiff=diff;
			}
		}
		System.out.println(maxdiff);
	}
}
