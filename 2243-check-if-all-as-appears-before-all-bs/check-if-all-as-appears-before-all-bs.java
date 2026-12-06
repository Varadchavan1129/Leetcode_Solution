class Solution {
    public boolean checkString(String s) {
        int n = s.length();
        int ct = 0;
        for(int i=0;i<n;i++){
            if(s.charAt(i)=='a'&&ct==1) {
                    return false;
            }
            else if(s.charAt(i)=='b') {
                    ct=1;
            }
        }
        return true;
    }
}