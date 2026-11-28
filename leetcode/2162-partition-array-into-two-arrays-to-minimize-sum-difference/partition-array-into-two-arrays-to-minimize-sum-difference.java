
class Solution {

    private void generate(int index, int end, int count, long sum,
                          int[] nums, List<Long>[] dp) {

        if (index == end) {
            dp[count].add(sum);
            return;
        }

        // Don't take current element
        generate(index + 1, end, count, sum, nums, dp);

        // Take current element
        generate(index + 1, end, count + 1,
                 sum + nums[index], nums, dp);
    }

    public int minimumDifference(int[] nums) {

        int n = nums.length / 2;

        List<Long>[] left = new ArrayList[n + 1];
        List<Long>[] right = new ArrayList[n + 1];

        for (int i = 0; i <= n; i++) {
            left[i] = new ArrayList<>();
            right[i] = new ArrayList<>();
        }

        // Recursively generate subset sums
        generate(0, n, 0, 0, nums, left);
        generate(n, 2 * n, 0, 0, nums, right);

        for (List<Long> list : right) {
            Collections.sort(list);
        }

        long totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }

        long ans = Long.MAX_VALUE;

        for (int k = 0; k <= n; k++) {

            for (long x : left[k]) {

                long target = totalSum / 2 - x;

                List<Long> list = right[n - k];

                int low = 0;
                int high = list.size() - 1;

                while (low <= high) {
                    int mid = low + (high - low) / 2;

                    if (list.get(mid) < target) {
                        low = mid + 1;
                    } else {
                        high = mid - 1;
                    }
                }

                if (low < list.size()) {
                    long sum1 = x + list.get(low);
                    ans = Math.min(ans, Math.abs(totalSum - 2 * sum1));
                }

                if (low > 0) {
                    long sum1 = x + list.get(low - 1);
                    ans = Math.min(ans, Math.abs(totalSum - 2 * sum1));
                }
            }
        }

        return (int) ans;
    }
}
