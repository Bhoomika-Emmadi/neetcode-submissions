class Solution {
    public int characterReplacement(String s, int k) {

        int res=0, n=s.length(), max=0, l=0,r=0,sum=0;

        Map<Character, Integer> map = new HashMap<>();
        
        if(n<=1 || k>n) return n;

        while(l<=r && r<n){
            char ch = s.charAt(r);
            map.put(ch, map.getOrDefault(ch, 0)+1);
            max=0;
            sum=0;
            for(char key: map.keySet()){
                max = Math.max(max, map.get(key));
                sum +=map.get(key);
            }
            sum -= max; 
            if(sum ==k){
                res = Math.max(res, sum+max);
                r++;
                
            }else if(sum < k){
                r++;
                res = Math.max(res, sum+max);
            }else if( sum > k){
                char lt = s.charAt(l);
                map.put(lt, map.getOrDefault(lt, 0)-1);
                map.put(ch, map.getOrDefault(ch, 0)-1);
                l++; 
            }
        }
        return res;
        
    }
}
