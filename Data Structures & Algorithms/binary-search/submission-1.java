class Solution {
    public int search(int[] nums, int target) {
        int n = nums.length;
       return binaySearch(0,n-1,nums, target);

        
    }

    int binaySearch(int l, int r, int[] nums, int target){
        int mid = (l+r)/2;
        
        if(l>r) return -1;
        System.out.println(l+" , "+r);
        if(nums[mid] == target){
            return mid;
        }
        if(nums[mid]<target){
            l=mid+1;
        }else{
            r=mid-1;
        }
        return binaySearch(l, r,nums, target);
    }
}
