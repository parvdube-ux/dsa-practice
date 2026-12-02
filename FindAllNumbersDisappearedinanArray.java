
import java.util.*;

class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {

        int n = nums.length;

        HashMap<Integer, Integer> map = new HashMap<>();

        // Initialize frequency of every number from 1 to n
        for (int i = 1; i <= n; i++) {
            map.put(i, 0);
        }

        // Count occurrences
        for (int i = 0; i < n; i++) {
            map.put(nums[i], map.get(nums[i]) + 1);
        }

        // Collect numbers with frequency 0
        List<Integer> ans = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            if (map.get(i) == 0) {
                ans.add(i);
            }
        }

        return ans;
    }
}
