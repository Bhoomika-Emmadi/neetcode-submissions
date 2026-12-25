class Solution {
    public int maxArea(int[] heights) {
        int n = heights.length, ans = 0;
       

        int s =0, e=n-1;
        while(s<e){
            int min = Math.min(heights[s], heights[e]);
            ans = Math.max(ans, (min*(e-s)));
            if(heights[s]<heights[e]){
                s++;
            }else{
                e--;
            }
        }
        return ans;
        
    }
}
