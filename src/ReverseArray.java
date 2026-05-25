public class ReverseArray {

    Integer[] arr={1,2,3,5};

    public  <T> void reverse(T[] arr) {

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {

            T temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }
}
