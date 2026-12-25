class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        int max = piles[0], l=0, r=0, mid=0, n= piles.length,res=Integer.MAX_VALUE;
        long sum=0;

        for(int i: piles){
            max= Math.max(max, i);
        }

        l=1; r=max; 

        while(l<=r ){
            mid= (l+r)/2;
            sum=0;
            for(int i=0;i<n ;i++){
                
                long temp = piles[i]/mid;
                sum +=piles[i]%mid == 0 ? temp : temp+1;
            }
            
            if(sum<=h) {
                res = mid< res ? mid: res;
                r=mid-1;
            }
            else  l=mid+1;


        }

        return res;

        
    }
}
