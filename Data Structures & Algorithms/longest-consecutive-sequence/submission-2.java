class Solution {
    public int longestConsecutive(int[] nums) {
        //bruteforce
        Set<Integer> set = new HashSet<>();
        int n = nums.length, counter=0;

        for(int i=0;i<n;i++){
            set.add(nums[i]);
        }

        for(int num : set){
            if(!set.contains(num - 1)){
                int cur = num;
                int k=0;
                while(set.contains(cur++)){
                    k++;
                }
                counter = counter < k ? k : counter;
            }

        }
        return counter;
        
    }
}
