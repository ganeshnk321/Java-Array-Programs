/*import java.util.*;
class MergeSort
{
	public static int[] divide(int[] arr, int low,int high)
	{
		if(low<high)
		{
			int mid=(low+high)/2;
			divide(arr,low,mid);
			divide(arr,mid+1,high);
			merge(arr,low,mid,high);
		}
		return arr;
	}
	public static void merge(int[] arr,int low,int mid,int high)
	{
		int n1=mid+1 - low;
		int n2=high-mid;
		int leftarr[]=new int[n1];
		int rightarr[]=new int[n2];
		for(int i=0;i<n1;i++)
			leftarr[i]=arr[low+i];
		for(int j=0;j<n2;j++)
			rightarr[j]=arr[mid+1+j];
		int i=0,j=0,k=low;
		while(i<n1 && j<n2)
		{
			if(leftarr[i]<rightarr[j])
			{
				arr[k]=leftarr[i];
				i++;
			}else{
				arr[k]=rightarr[j];
				j++;
			}
			k++;
		}
		while(i<n1)
		{
			arr[k]=leftarr[i];
			i++;
			k++;
		}
		while(j<n2)
		{
			arr[k]=rightarr[j];
			j++;
			k++;
		}
	}
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the array size..");
		int arr[]=new int[sc.nextInt()];	
		System.out.println("Enter the array elements..");
		for(int i=0;i<arr.length;i++)
			arr[i]=sc.nextInt();
			int[] arr1=divide(arr,0,arr.length-1);
			System.out.println(Arrays.toString(arr1));
	}
}
*/
import java.util.*;

class MergeSort {
    public static void mergeSort(int[] arr) {
        int[] temp = new int[arr.length]; // helper array
        divide(arr, temp, 0, arr.length - 1);
    }

    private static void divide(int[] arr, int[] temp, int low, int high) {
        if (low < high) {
            int mid = (low + high) / 2;
            divide(arr, temp, low, mid);
            divide(arr, temp, mid + 1, high);
            merge(arr, temp, low, mid, high);
        }
    }

    private static void merge(int[] arr, int[] temp, int low, int mid, int high) {
        // Copy the elements into helper array
        for (int i = low; i <= high; i++) {
            temp[i] = arr[i];
        }

        int i = low;      // left half pointer
        int j = mid + 1;  // right half pointer
        int k = low;      // merged array pointer

        while (i <= mid && j <= high) {
            if (temp[i] <= temp[j]) {
                arr[k] = temp[i];
                i++;
            } else {
                arr[k] = temp[j];
                j++;
            }
            k++;
        }

        // Only need to copy the remaining left half elements
        while (i <= mid) {
            arr[k] = temp[i];
            i++;
            k++;
        }

        // No need to copy the right half because it's already in place
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the array size:");
        int arr[] = new int[sc.nextInt()];

        System.out.println("Enter the array elements:");
        for (int i = 0; i < arr.length; i++)
            arr[i] = sc.nextInt();

        mergeSort(arr);

        System.out.println("Sorted array: " + Arrays.toString(arr));
    }
}
