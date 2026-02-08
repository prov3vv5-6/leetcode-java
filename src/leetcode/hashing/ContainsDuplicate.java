package leetcode.hashing;
import java.util.HashSet;

/*
 * LeetCode #217
 * Title: Contains Duplicate
 * Difficulty: Easy
 * Pattern: HashSet
 * Time: O(n)
 * Space: O(n)
 */

public class ContainsDuplicate {

    public static boolean containsDuplicate(int[] nums) {
        HashSet<Integer> numbers = new HashSet<>();
        for (int n : nums) {
            if (!numbers.add(n)) {
                return true;
            }
        }
        return false;
    }
}
