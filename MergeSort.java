public class MergeSort{
	public static void main(String[] args){
		int[] arr = {11, 7, 12, 14, 23, 56, 78, 89, 99, 12, 19, 1, 6, 18, 8, 20 };
		int[] arr2 = {25, 44, 16, 62, 76, 19, 12, 5, 25, 9};
		int[] arr3 = {12, 14, 3, 8, 20, 9, 26};
		int[] arr4 = {12, 4, 2, 8, 5};
		int[] arr5 = {3, 17, 18, 1,24, 2, 19};

		//printArray(arr);
		//printArray(arr2);//change for different array
		mergeSort(arr, 0, arr.length-1);//change for different array
		System.out.println("done");
		printArray(arr);

	}
	
	public static void printArray(int[] a){
		for(int elt: a){
			System.out.print(elt + "  ");
		}
		System.out.println();
	}

	/* Pre: recieves an array of ints
	 * Post: array is sorted in ascending order
	 */

	public static void mergeSort (int[] a, int l, int r){
		if (l >= r) return;

		int middle = (l + r)/ 2;

	    mergeSort(a, l, middle);
		mergeSort(a, middle + 1, r);
		merge(a, l, r);
		//printArray(a);
	
    }

public static void merge(int[] a, int left, int right){
	
	int[] temp = new int[right - left + 1];
	if (left >= right ) return;

	int mid = (left + right)/2; 
	int i = 0;//fills temp array
	int leftIndex = left;
	int rightIndex = mid + 1; 

	while ((leftIndex <= mid) && (rightIndex <= right)){
	  if (a[leftIndex] <= a[rightIndex]){
  		temp[i]= a[leftIndex];
		leftIndex++;
 		} else{
	 		temp[i]= a[rightIndex];
	 		rightIndex++;
		 }
		 i++;
	}

	while (leftIndex <= mid){
		temp[i] = a[leftIndex];
		leftIndex++;
		i++;
		}
	while (rightIndex <= right){
		temp[i] = a[rightIndex];
		rightIndex++;
		i++;
	}
	for (i  = left; i <= right; i++){
		a[i] = temp[i-left];
	}
	
}

/* Pre: recieves an array of ints and two indexes
	 * Post: the values in the two indexes are swaped
	 */
	public static void swap(int[] data, int spot1, int spot2)
	{
		int temp 	= data[spot1];
		data[spot1]	= data[spot2];
		data[spot2]	= temp;
	}
}