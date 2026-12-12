class Solution {
    public int numOfSubarrays(int[] arr, int k, int th) {
        int n = arr.length;
        int sum = 0;
        int ans = 0;
        for(int i=0;i<k;i++){
            sum += arr[i];
        }
        if(sum/k >= th)ans++;
        int max = sum;
        for(int i=k;i<n;i++){
            sum -= arr[i-k];
            sum += arr[i];
            if(sum/k>=th) ans++;
        }
        return ans;
    }
}