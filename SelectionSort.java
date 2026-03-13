public class SelectionSort{
    
    public static void selection(int[] a){
		int n = a.length;
		for (int i= 0; i < n; i++){
			int minPos = i;
			for (int j = i+1; j < n; j++){
				if (a[j] < a[minPos]){
					minPos = j;
				}
			}
			int temp = a[i];
			a[i] = a[minPos];
			a[minPos] = temp;			
			//printArray(a);
		}

	}

	public static void printArray(int[] a){
		for(int elt: a){
			System.out.print(elt + "  ");
		}
		System.out.println();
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
      
        public static void main(String[] args){
		int[] arr = {11, 7, 12, 14, 19, 1, 6, 18, 8, 20 };
		int[] arr2 = {25, 44, 16, 62, 76, 19, 12, 5, 25, 9};
		int[] arr3 = {12, 14, 3, 8, 20, 9, 26};
		int[] arr4 = {12, 4, 2, 8, 5};
		int[] arr5 = {3, 17, 18, 1, 24, 2, 19};

		printArray(arr2);
		selection(arr2);
		System.out.println("done");
		printArray(arr2);
	}
	
  
}