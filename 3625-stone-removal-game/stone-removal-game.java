class Solution {
    public boolean canAliceWin(int n) {
        int x = 10;
        while(n>=x){

            n -= x;
            x--;

            if(n<x) return true;

            n-= x;
            x--;
        }

        return false;
    }
}