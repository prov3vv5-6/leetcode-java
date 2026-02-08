package leetcode;

import leetcode.hashing.ContainsDuplicate;
import leetcode.hashing.TwoSum;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        // Contains Duplicate
        int[] nums = {1, 2, 2, 3, 4};
        System.out.println("Contains Duplicate: " + ContainsDuplicate.containsDuplicate(nums));

        // Two Sum
        int[] nums2 = {2, 7, 11, 15};
        int target = 9;
        System.out.println("Two Sum: " + Arrays.toString(TwoSum.twoSum(nums2, target)));
    }
}
