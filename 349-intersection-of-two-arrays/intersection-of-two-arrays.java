class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int m = nums2.length;
        HashSet<Integer>set = new HashSet<>();
         HashSet<Integer>set1 = new HashSet<>();
        for(int i=0;i<n;i++){
            set.add(nums1[i]);
        }
        
        for(int i=0;i<m;i++){
            if(set.contains(nums2[i])){
                set1.add(nums2[i]);
            }
        }

        int[] ans = new int[set1.size()];
        int i = 0;
        for(int x:set1){
                ans[i++] = x;
        }

        return ans;
    }
}