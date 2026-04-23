public class RecurisonBinarysearch {
    
    public static int BinarySearch(int[]arr, int low, int high, int target) {
        
        // Base case: not found
        if (low > high) {
            return -1;
        }
        
        int mid = (low + high) / 2;
        
        // Found
        if (arr[mid] == target) {
            return mid;
        }
        
        // Search left half
        if (target < arr[mid]) {
            return BinarySearch(arr, low, mid - 1, target);
        }
        
        // Search right half
        return BinarySearch(arr, mid + 1, high, target);
    }
    
    public static void main(String[] args) {
        int[] arr = {10,20,30,40,50,60,70};
        int target = 50;
        
        int result = BinarySearch(arr, 0, arr.length - 1, target);
        
        if (result != 1) {
            System.out.println("Element found at Index:" + result);
        } else {
            System.out.println("Element not found");
        }    
    }
}
