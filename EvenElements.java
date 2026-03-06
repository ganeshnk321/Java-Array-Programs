import java.util.Scanner;
class EvenElements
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
		for(int i=0;i<=arr.length-1;i++){
			if(arr[i]%2==0)
			System.out.println(arr[i]);
		}
	}
}