class Solution {
    public int maxVowels(String s, int k) {
        int n = s.length();
        int ct = 0;
        for(int i=0;i<k;i++){
            char ch = s.charAt(i);
            // if(s.charAt(i)=='a'||s.charAt(i)=='e'||s.charAt(i)=='i'||s.charAt(i)=='o'||s.charAt(i)=='u') ct++;
            if(isVowel(ch)){
                ct++;
            }
        }
        int max = ct;
        for(int i=k;i<n;i++){
             if(isVowel(s.charAt(i-k))){
                ct--;
             }
             if(isVowel(s.charAt(i))) ct++;
            // if(s.charAt(i)=='a'||s.charAt(i)=='e'||s.charAt(i)=='i'||s.charAt(i)=='o'||s.charAt(i)=='u') ct++;
            max = Math.max(max,ct);

        }
        return max;
    }
    private boolean isVowel(char ch){
        if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') return true;
        else return false;
    }
}