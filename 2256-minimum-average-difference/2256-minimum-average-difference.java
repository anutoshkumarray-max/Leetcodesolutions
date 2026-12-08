
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] prefix = new long[n];
        prefix[0] = nums[0];
        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }
        long total = prefix[n - 1];
        long mindiff = Long.MAX_VALUE;
        int ans = -1;
        for (int i = 0; i < n; i++) {
            long leftsum = prefix[i];
            long leftAvg = leftsum / (i + 1);
            long rightsum = total - leftsum;
            long rightAvg = 0;
            if (i != n - 1) {
                rightAvg = rightsum / (n - i - 1);
            }
            long diff = Math.abs(leftAvg - rightAvg);
            if (diff < mindiff) {
                mindiff = diff;
                ans = i;
            }
        }
        return ans;
    }
}
