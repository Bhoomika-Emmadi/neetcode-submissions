class Solution {
    public int trap(int[] height) {

        int n = height.length, ans=0;

        int[] pf = new int[n];
        int[] sf = new int[n];
        pf[0] = height[0];
        sf[n-1] = height[n-1];

        for(int i=1, j=n-2;i<n;i++, j--){
            pf[i] = Math.max(pf[i-1], height[i]);
            sf[j] = Math.max(sf[j+1], height[j]);
            

        }
        // System.out.print(Arrays.toString(sf));
        for(int i=0;i<n;i++){
            ans += Math.min(pf[i],sf[i]) - height[i];
            // System.out.print(Math.min(pf[i],sf[i]) - height[i]+" ");
        }
        return ans;


        
    }
}
