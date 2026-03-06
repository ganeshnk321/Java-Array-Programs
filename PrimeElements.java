import java.util.Scanner;
class PrimeElements
{
	public static boolean isPrime(int n)
	{
		if(n==1)
			return false;
		else{
		for(int i=2;i<=n/2;i++)
		{
			if(n%i==0)
				return false;
		}
		}
		return true;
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
		for(int i=0;i<=arr.length-1;i++){
			if(isPrime(arr[i]))
			System.out.println(arr[i]);
		}
	}
}