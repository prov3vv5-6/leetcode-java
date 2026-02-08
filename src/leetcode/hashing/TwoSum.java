package leetcode.hashing;
//import java.util.Hashset;

public class TwoSum {
    public static int[] twoSum(int[] nums, int target) {
        // Empty array that will hold the two indices for our solution
        int[] result = new int[2];
        // Outer loop to loop through array
        for(int i = 0; i < nums.length; i++){
            // Inner loop to loop through the array starting at index i + 1
            for(int j = i + 1; j < nums.length; j++){
                if(nums[i] + nums[j] == target){
                    result[0] = i;
                    result[1] = j;
                }
            }
        }
        return result;
    }
}
