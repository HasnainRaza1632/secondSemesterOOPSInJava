package sorting;

public class selectionSort {
    public static void main(String[] args) {
        int[] arr = {7, 6, 5, 4, 1};

        for(int i = 0 ; i < arr.length ; i++){
            int smallIndex = i;
            for(int j = i+1 ; j < arr.length; j++){
                if (arr[smallIndex] > arr[j]) {
                    smallIndex = j;
                }
            }

            int temp = arr[smallIndex];
            arr[smallIndex] = arr[i];
            arr[i] = temp;

        }

        for(int i = 0 ; i < arr.length;i++){
            System.out.print(arr[i] + " ");
        }
    }
}
