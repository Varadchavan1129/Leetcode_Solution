class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        HashMap<Integer,Integer>map = new HashMap<>();
        long sum =0;
        long max=0;
        int left=0;
        int n = nums.length;
        for(int r=0;r<n;r++){
            sum +=nums[r];
            map.put(nums[r],map.getOrDefault(nums[r],0)+1);
            if(r-left+1>k){
                sum-=nums[left];
int count = map.getOrDefault(nums[left], 0);
                if (count == 1) {
                    map.remove(nums[left]);
                } else {
                    map.put(nums[left], count - 1);
                }

                left++;
            }
            if(r-left+1==k && map.size()==k){
                max = Math.max(max,sum);
            }
        }
        return max;
    }
}