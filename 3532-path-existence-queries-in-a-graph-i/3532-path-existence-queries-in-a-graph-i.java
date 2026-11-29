class Solution {
    public boolean[] pathExistenceQueries(int n, int[] nums, int maxDiff, int[][] queries) {
        int idx = 0;
        int arr[] = new int[n];

        for (int i = 1; i < n; i++) {
            if (Math.abs(nums[i] - nums[i - 1]) > maxDiff) {
                idx++;
            }
            arr[i] = idx;
        }

        boolean[] ans = new boolean[queries.length];

        for (int i = 0; i < queries.length; i++) {
            int u = queries[i][0];
            int v = queries[i][1];

            if (arr[u] == arr[v]) {
                ans[i] = true;
            }
        }

        return ans;
    }
}