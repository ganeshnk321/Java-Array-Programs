import java.util.*;
class InsertionSort 
{
	public static int[] insertionsort(int arr[])
	{
		for(int i=1;i<arr.length;i++)
		{
			int key=arr[i];
			int j=i-1;
			while(j>=0 && arr[j]>key)
			{
				arr[j+1]=arr[j];
				j--;
			}
			arr[j+1]=key;
		}
		return arr;
	}
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of the array:");
		int arr[]=new int[sc.nextInt()];
		System.out.println("Enter the array elements..");
		for(int i=0;i<=arr.length-1;i++)
			arr[i]=sc.nextInt();
		//insertionsort(arr);
		System.out.println(Arrays.toString(insertionsort(arr)));
	}	
}
