class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length(), res = 0;

        if(n<2){
            return n;
        }
       
       for(int i=0;i<n;i++){
        Set<Character> set = new HashSet<>();
        // set.add(s.charAt(i));
        for(int j=i;j<n;j++){
            set.add(s.charAt(j));
            if(set.size()!= j-i+1){
                break;
            }
            res = Math.max(res, set.size());
        }
       }
       return res;
    }
}
