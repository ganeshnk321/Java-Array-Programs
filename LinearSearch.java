import java.util.*;
class LinearSearch
{
	public static boolean isKeyfound(int[] a,int key)
	{
		for(int i=0;i<=a.length-1;i++)
		{
			if(a[i]==key)
				return true;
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
			if(isKeyfound(arr, key))
			System.out.println("Key elements found");
			else
			System.out.println("Key element not found");
	}
}