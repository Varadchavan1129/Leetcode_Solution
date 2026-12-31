class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map = new HashMap<>();
        for(String s:arr){
            map.put(s,map.getOrDefault(s,0)+1);
        }
        int ct = k;
        // for(Map.Entry<String,Integer> x : map.entrySet()){
        //         String s = x.getKey();
        //         int v = x.getValue();
        //         if(v==1){
        //             ct--;
        //             if(ct==0)return s;
        //         }
        // }
        for(String s:arr){
            if(map.get(s)==1){
                ct--;
                if(ct==0)return s;
            }
        }
        return "";
    }
}