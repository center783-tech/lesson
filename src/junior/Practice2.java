package junior;

public class Practice2 {
    public static void main(String[] args) {
        // int [] numbers = {1, 3, 6, 4, 9};
        // reverseArray(numbers);
        // for (int i=0; i < numbers.length; i++) {
        //     System.out.print(numbers[i] + " ");
        // }
        int [] containsDuplicate = {20, 20, 30, 40, 50};
        System.out.println(containsDuplicate(containsDuplicate));

    }

    // public static int [] 

    public static boolean containsDuplicate(int[] nums){
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] == nums[j]) {
                    return true;
                }
            }
        }
        return false;

    }
    public static void reverseArray(int[] arr) {
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
         int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }
}
