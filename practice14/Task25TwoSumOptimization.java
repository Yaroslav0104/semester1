package semester1.practice14;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Task25TwoSumOptimization {
    static class SearchResult {
        final int[] indices;
        final long operations;

        SearchResult(int[] indices, long operations) {
            this.indices = indices;
            this.operations = operations;
        }
    }

    public static SearchResult twoSumNaive(int[] nums, int target) {
        long ops = 0;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                ops++;
                if (nums[i] + nums[j] == target) {
                    return new SearchResult(new int[]{i, j}, ops);
                }
            }
        }
        return new SearchResult(new int[]{-1, -1}, ops);
    }

    public static SearchResult twoSumFast(int[] nums, int target) {
        long ops = 0;
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            ops++;
            int complement = target - nums[i];
            Integer idx = seen.get(complement);
            if (idx != null) {
                return new SearchResult(new int[]{idx, i}, ops);
            }
            seen.put(nums[i], i);
        }
        return new SearchResult(new int[]{-1, -1}, ops);
    }

    public static void main(String[] args) {
        int n = 5_000;
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = i;
        }
        int target = (n - 2) + (n - 1);

        SearchResult naive = twoSumNaive(nums, target);
        SearchResult fast = twoSumFast(nums, target);

        System.out.println("O(n^2) індекси: " + Arrays.toString(naive.indices) + ", операцій: " + naive.operations);
        System.out.println("O(n)   індекси: " + Arrays.toString(fast.indices) + ", операцій: " + fast.operations);
    }
}
