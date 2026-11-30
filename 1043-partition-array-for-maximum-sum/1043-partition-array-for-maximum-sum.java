// class Solution {
//     public int maxSumAfterPartitioning(int[] arr, int k) {
//         int dp[] = new int[arr.length];
//         Arrays.fill(dp, -1);
//         return f(0, arr, k, dp);
//     }
//     int f(int idx, int[] arr, int k, int[] dp){
//         if(idx == arr.length) return 0;
//         if(dp[idx] != -1) return dp[idx];
//         int len = 0, max = -1, ans = -1;
//         for(int i = idx; i < Math.min(arr.length, idx + k); i++){
//             len++;
//             max = Math.max(max, arr[i]);
//             int sum = (max*len) + f(i+1, arr, k, dp);
//             ans = Math.max(sum, ans);
//         }
//         return dp[idx] = ans;
//     }
// }
class Solution {
    public int maxSumAfterPartitioning(int[] arr, int k) {
        int dp[] = new int[arr.length + 1];
        for(int idx = arr.length - 1; idx >= 0; idx--){
            int len = 0, max = -1, ans = -1;
            for(int i = idx; i < Math.min(arr.length, idx + k); i++){
                len++;
                max = Math.max(max, arr[i]);
                int sum = (max*len) + dp[i+1];
                ans = Math.max(sum, ans);
            }
            dp[idx] = ans;
        }
        return dp[0];
    }
}