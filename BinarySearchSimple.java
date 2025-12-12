public class BinarySearchSimple {
    public static void main(String[] args) {

        int arr[] = {2, 5, 7, 10, 14, 20};  // sorted array
        int key = 10;                       // number to search

        int start = 0;
        int end = arr.length - 1;
        int mid;

        while (start <= end) {
            mid = (start + end) / 2;

            if (arr[mid] == key) {
                System.out.println("Found at index: " + mid);
                return;  // end program here
            }
            else if (key > arr[mid]) {
                start = mid + 1;  // search right half
            }
            else {
                end = mid - 1;    // search left half
            }
        }

        System.out.println("Not found");
    }
}
