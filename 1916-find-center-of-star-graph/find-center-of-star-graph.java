class Solution {
    public int findCenter(int[][] edge) {
        // int n = edge.length;
        // int m = edge[0].length;
        // int ele1 = edge[0][0];
        // int ct1 = 1;
        // int ele2 = edge[0][1];
        // int ct2 = 1;
        // for(int i=1;i<n;i++){
        //     for(int j=0;j<m;j++){
        //             if(ele1==edge[i][j]) ct1++;
        //             else if(ele2==edge[i][j]) ct2++;
        //     }
        // }
        // if(ct1==n) return ele1;
        // else return ele2;

        if(edge[0][0]==edge[1][0] || edge[0][0]==edge[1][1]) return edge[0][0];
        else return edge[0][1];
    }
}