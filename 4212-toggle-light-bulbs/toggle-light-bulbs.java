class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer>map = new HashMap<>();
        List<Integer> ans = new ArrayList<>();
        for(int x:bulbs){
            map.put(x,map.getOrDefault(x,0)+1);
        }
        for(Map.Entry<Integer,Integer> x: map.entrySet()){
            int y = x.getKey();
            int z = x.getValue();
            if(z%2!=0){
                ans.add(y);
            }
        }
        Collections.sort(ans);
        return ans;
    }
}