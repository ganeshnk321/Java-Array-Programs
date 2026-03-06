import java.util.*;
class Practice 
{
	/*============BUBBLE SORT=============
	public static int[] bubbleSort(int[] a)
	{
		for(int i=0;i<=a.length-1;i++)
		{
			for(int j=0;j<a.length-1-i;j++)
			{
				if(a[j]>a[j+1])
				{
				int temp=a[j+1];
				a[j+1]=a[j];
				a[j]=temp;
				}
			}
		}
		return a;
	}*/
	/*==================INSERTION SORT================
	public static int[] insertionSort(int[] arr)
	{
		for(int i=0;i<arr.length;i++)
		{
			int key = arr[i];
			int j=i-1;
			while(j>=0 && arr[j]>key)
			{
				arr[j+1]=arr[j];
				j--;
			}
			arr[j+1]=key;
		}
		return arr;
	}*/
	/*==========SELECTION SORT=============
	public static int[] selectionSort(int[] arr)
	{
		for(int i=0;i<arr.length-1;i++)
		{
			int min=i;
			for(int j=i+1;j<arr.length;j++)
			{
				if(arr[min]>arr[j])
				{
					int temp=arr[min];
					arr[min]=arr[j];
					arr[j]=temp;
				}
			}
		}
		return arr;
	}*/
	/*public static void partition(int[] arr,int low,int high)
	{
		if(low<high)
		{
			int pi=quick(arr,low,high);
			partition(arr,low,pi-1);
			partition(arr,pi+1,high);
		}
	}
	public static int quick(int[] arr,int low,int high)
	{
		int pivot=arr[high];
		int i=low-1;
		for(int j=low;j<high;j++)
		{
			if(arr[j]<pivot)
			{
				i++;
				int temp=arr[i];
				arr[i]=arr[j];
				arr[j]=temp;
			}
		}
			int temp=arr[i+1];
			arr[i+1]=arr[high];
			arr[high]=temp;
		    return i+1;
	}*/
	public static void merge(int[] arr)
	{
		int[] temp=new int[arr.length];
		divide(arr,temp,0,arr.length-1);
	}
	public static void divide(int[] arr,int[] temp,int low,int high)
	{
		if(low<high)
		{
			int mid=(low+high)/2;
			divide(arr,temp,low,mid);
			divide(arr,temp,mid+1,high);
			mergeSort(arr,temp,low,mid,high);
		}
	}
	public static void mergeSort(int[] arr,int[] temp,int low,int mid,int high)
	{
		for(int i=0;i<arr.length;i++)
		{
			temp[i]=arr[i];
		}
		int i=low;
		int j=mid+1;
		int k=low;
		while(i<=mid && j<=high)
		{
			if(temp[i]<=temp[j])
			{
				arr[k]=temp[i];
				i++;
			}else{
				arr[k]=temp[j];
				j++;
			}
			k++;
		}
		while(i<=mid)
		{
			arr[k]=temp[i];
			i++;
			k++;
		}
	}
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size:");
		int size=sc.nextInt();
		int arr[]=new int[size];
		System.out.println("Enter the elements");
		for(int i=0;i<=arr.length-1;i++)
			arr[i]=sc.nextInt();
		merge(arr);
		System.out.println(Arrays.toString(arr));
	}
}
