//? Create Array: - (Intially it give 0 in each index)

// public static void main(String[] args) {
//         int a[] = new int[5];

//         for(int i=0;  i<a.length; i++){
//             System.out.println(a[i]);
//         }
// }

//~ Missing value in Array

class MissingNumberInArray {

	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 5, 6, 7, 8, 9 };
		int max = arr[0];
		for (int i = 1; i < arr.length; i++) {
			if (arr[i] > max) {
				max = arr[i];
			}
		}
		int[] hash = new int[max + 1];
		int res = hashArray(arr, hash);
		System.out.println(res);

	}

	public static int hashArray(int[] arr, int[] hash) {

		for (int i = 0; i < arr.length; i++) {
			hash[arr[i]]++;

		}
		for (int i = 1; i < hash.length; i++) {
			if (hash[i] == 0) {
				return i;
			}

		}
		return -1;

	}

}
