class Solution {
    public int maxArea(int[] heights) {
        int n = heights.length, ans = 0;
        int[] pf = new int[n];
        int[] sf = new int[n];
        pf[0] = heights[0];
        sf[n-1] = heights[n-1];
        for(int i=1, j=n-2 ;i<n;i++, j--){
            pf[i] = Math.max(pf[i-1], heights[i]);
            sf[j] = Math.max(sf[j+1], heights[j]);
        }

        for(int i=0;i<n;i++){
            pf[i] = Math.min(pf[i], sf[i]);
            // System.out.print(" "+ pf[i]);
        }

        int s =0, e=n-1;
        while(s<e){
            int min = Math.min(pf[s], pf[e]);
            ans = Math.max(ans, (min*(e-s)));
            if(pf[s]<pf[e]){
                s++;
            }else{
                e--;
            }
        }
        return ans;
        
    }
}
