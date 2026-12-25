class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {

        int n = matrix.length, m = matrix[0].length, l=0,r=0, mid=0, row=0, closest=0;

        
            System.out.println(" n: "+n+", m: "+m);
        //edge cases
        if(target < matrix[0][0] || target > matrix[n-1][m-1]) return false;

        //find the target row- 0 wise

        l=0;r=n-1;mid=0;
        if(target == matrix[0][0]) return true;


        while(l<=r){
            mid = (l+r)/2;

            if(target == matrix[mid][0]) return true;
            else if(target < matrix[mid][0]) r = mid-1;
            else{
                closest = mid;
                l=mid+1;
            } 

            // if(l==r){
            //     mid = (l+r)/2;
            //     if(target == matrix[mid][0]) return true;
            //     break;
            // }
            
        }
        System.out.println("row: "+closest);
        // 1 3 6 9 10 15
        //find the target col wise
        row = closest; mid=0; l=0; r=m-1;
        
            System.out.println("2. l: "+l+", r: "+r);

        while(l<=r){
            mid = (l+r)/2;

            if(target == matrix[row][mid]) return true;
            else if(target < matrix[row][mid]) r = mid-1;
            else l=mid+1;
            System.out.println("2. mid: "+mid);
            
            System.out.println("2. l: "+l+", r: "+r);
        }
        return false;
        
    }
}
