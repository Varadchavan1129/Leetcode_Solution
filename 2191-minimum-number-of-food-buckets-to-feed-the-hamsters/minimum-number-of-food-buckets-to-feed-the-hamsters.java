class Solution {
    public int minimumBuckets(String ham) {
        int n = ham.length();
        int i = 0;
        int ct = 0;
        while(i<n){
            if(ham.charAt(i)=='H'){
                if(i+1<n && ham.charAt(i+1)=='.'){
                    ct++;
                    i +=3;
                } else if(i>0 && ham.charAt(i-1)=='.'){
                    i++;
                    ct++;
                }
                else{
                    return -1;
                }
            }else{
                i++;
            }
        }
        return ct;
    }
}