public class Recursion1{
		public static void main(String[] args) {
			int[] arr = {1,2,3,100,10,4,5,-3};
			System.out.println(findSum(arr, arr.length));
			System.out.println(findMin(arr, arr.length));
		}
		//Return sum of elements in A[0..N-1] using recursion
		//Precondition: n >= 0
		public static int findSum(int A[], int n){
			if (n == 0) return 0;
			return A[n-1] + findSum(A, n-1); 
		}
		//Recursive Minimum
		// Precondition: n >= 1 (size of the array)
		public static int findMin(int A[], int n){
			if (n == 1) return A[0];
			return Math.min(A[n-1], findMin(A, n-1));	
		}
	}