import java.util.Scanner;
class SmallestElementInArray 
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
		/*int small=arr[0];
		for(int i=0;i<=arr.length-1;i++)
		{
			if(arr[i]<small)
			small=arr[i];
		}*/
		int first,second;
		if(arr[0] < arr[1])
		{
			first=arr[0];
			second=arr[1];
		}else{
			first=arr[1];
			second=arr[0];
		}
		for(int i=2;i<arr.length;i++)
		{
			if(arr[i] < first)
			{
				second=first;
				first=arr[i];
			}else if(arr[i] < second && arr[i] != first)
				second = arr[i];
		}
		System.out.println(second);
	}
}
