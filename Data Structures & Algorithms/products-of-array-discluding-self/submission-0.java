class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];
        int[] pf = new int[n];
        int[] sf = new int[n];
        pf[0] = nums[0];
        sf[n-1] = nums[n-1];

        for(int i=1, j=n-2;i<n ;i++, j--){
            pf[i] = pf[i-1] * nums[i];
            sf[j] = sf[j+1] * nums[j];
        }
        res[0] = sf[1];
        res[n-1] = pf[n-2];
        


        for(int i=1;i<n-1;i++){
            
            res[i] = pf[i-1] * sf[i+1] ;
        }

        return res;
        
    }
}  
