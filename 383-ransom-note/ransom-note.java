class Solution {
    public boolean canConstruct(String ran, String magazine) {
        HashMap<Character,Integer> map = new HashMap<>();

        for(char x : magazine.toCharArray()){
            map.put(x,map.getOrDefault(x,0)+1);
        }

        for(char ch:ran.toCharArray()){
            if(!map.containsKey(ch)||map.get(ch)==0){
                return false;
            }
            map.put(ch,map.get(ch)-1);
        }
        return true;
    }
}