import java.util.*;
class ReverseArray 
{
	public static void main(String [] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size:");
		int size=sc.nextInt();
		int arr[]=new int[size];
		int arr1[]=new int[size];
		System.out.println("Enter the elements");
		for(int i=0;i<=arr.length-1;i++)
		{
			arr[i]=sc.nextInt();
			arr1[--size]=arr[i];
		}
		System.out.println("Array 1 "+Arrays.toString(arr));
		System.out.println("Duplicated array "+Arrays.toString(arr1));
	}
}
