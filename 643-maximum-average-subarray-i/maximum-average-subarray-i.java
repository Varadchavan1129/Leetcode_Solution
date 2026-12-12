class Solution {
    public double findMaxAverage(int[] arr, int k) {
        int n = arr.length;
        int sum = 0;
        for(int i=0;i<k;i++){
            sum +=arr[i];
        }
        double avg =(double) sum/k;
        double max = avg;

        for(int i=k;i<n;i++){
            sum -= arr[i-k];
            sum += arr[i];
            avg = (double)sum/k;
            max = Math.max(max,avg);
        }
        return max;
    }
}