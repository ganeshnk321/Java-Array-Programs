import java.util.*;
class BinarySearch 
{
	public static boolean isKeyFound(int[] arr, int key)
	{
		int low=0;
		int high=arr.length-1;
		while(low<=high)
		{
		int mid=(low+high)/2;
		if(arr[mid]==key)
			return true;
		if(arr[mid]>key)
			high=mid-1;
		else
			low=mid+1;
		}	
		return false;
	}
	public static void main(String [] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size:");
		int size=sc.nextInt();
		int arr[]=new int[size];
		System.out.println("Enter the elements");
		for(int i=0;i<=arr.length-1;i++)
			arr[i]=sc.nextInt();
		System.out.println("Enter the key value to be searched:");
		int key=sc.nextInt();
		Arrays.sort(arr);
		if(isKeyFound(arr,key))
			System.out.println("Array element found");
		else
			System.out.println("Array element not found");
	}
		
	}
