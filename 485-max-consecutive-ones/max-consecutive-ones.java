class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int n = nums.length;
        int cnt = 0;
        int max = 0;
        for(int i=0;i<n;i++){
            if(nums[i]==1){
                cnt++;
               
            }
            else{
                max = Math.max(cnt,max);
                 cnt = 0;
                  
            }
        }
        return Math.max(cnt,max);
    }
}