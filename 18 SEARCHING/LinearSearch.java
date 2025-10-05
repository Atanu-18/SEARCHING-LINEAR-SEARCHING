public class LinearSearch {
    public static void main(String[] args) {
        int arr[] = {23,45,1,2,78};
        int target = 100;

        int ans = linearSearch(arr, target);
        System.out.println(ans);
    }

    // search in the array: return the index if itme is found 
    // otherwise if item not found return -1
    public static int linearSearch(int arr[], int target) {
        if (arr.length == 0) {
            return -1;
        }

        // run for a loop
        for (int i = 0; i < arr.length; i++) {
            // check for element at every index if it is = target
            int element = arr[i];
            if (element == target) {
                return i;
            }
        }

        // this line will be execute if none of the return statements above have executed
        // hence the target not found
        return -1;
    }

    // search the target and the return element
    public static int linearSearch1(int arr[], int target) {
        if (arr.length == 0) {
            return -1;
        }

        // run for a loop
        for (int element: arr) {
            // check for element at every index if it is = target
            // int element = arr[i];
            if (element == target) {
                return element;
            }
        }

        // this line will be execute if none of the return statements above have executed
        // hence the target not found
        return -1;
    }
    // search the target and the return true or false
    public static boolean linearSearch2(int arr[], int target) {
        if (arr.length == 0) {
            return false;
        }

        // run for a loop
        for (int element: arr) {
            // check for element at every index if it is = target
            // int element = arr[i];
            if (element == target) {
                return true;
            }
        }

        // this line will be execute if none of the return statements above have executed
        // hence the target not found
        return false;
    }

    

}

