class Solution {
    public int findDuplicate(int[] nums) {
        int n = nums.length;

        //edge cases
        // if(n==1)



        //bruteforce n^2

        for(int i=0;i<n;i++){
            int count=1;
            for(int j=0;j<n;j++){
                if(i==j) continue;
                if(nums[i] == nums[j]){
                    return nums[i];
                }
            }

        }

        //optimised n
        return 0;
        
    }
}
