class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        
        int n = nums.length;
        int[] res = new int[n-k+1];

        SortedMap<Integer, Integer> map = new TreeMap<>();

        for(int i=0;i<k;i++){
            map.put(nums[i], map.getOrDefault(nums[i],0)+1);
        }
        res[0] = map.lastKey();

        int s=0,e=k,pointer=1;
        while(e<n){
            //remove
            map.put(nums[s], map.get(nums[s])-1);
            if(map.get(nums[s]) == 0) map.remove(nums[s]);

            //add e
            map.put(nums[e], map.getOrDefault(nums[e],0)+1);

            res[pointer++] = map.lastKey();
            s++;
            e++;



        }
        return res;

        
    }
}
