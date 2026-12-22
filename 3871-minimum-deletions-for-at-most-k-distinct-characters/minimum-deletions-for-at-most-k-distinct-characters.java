class Solution {
    public int minDeletion(String s, int k) {
         HashMap<Character,Integer> map = new HashMap<>();
         for(char ch : s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
         }

         if(map.size()<=k)return 0;

         ArrayList<Integer> arr = new ArrayList<>();

         for(int x:map.values()){
            arr.add(x);
         }

         Collections.sort(arr);

         int del = 0;
         int rem = map.size() - k;

         for(int i=0;i<rem;i++){
            del +=arr.get(i);
         }
         return del;
    }
}