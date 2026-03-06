import java.util.*;
class  BubbleSort
{
	public static int[] bubblesort(int arr[])
	{
		for(int i=0;i<=arr.length-1;i++)
		{
			for(int j=0;j<(arr.length-1)-i;j++)
			{
				if(arr[j]>arr[j+1])
				{
					int temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
			}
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
		System.out.println("Array before sorting: "+Arrays.toString(arr));
		bubblesort(arr);
		System.out.println("Array after sorting: "+Arrays.toString(arr));
	}
}
