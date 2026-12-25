class Solution {
    public boolean isValidSudoku(char[][] board) {
        int n = 9, k = 3;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(board[i][j] != '.' && (
                 checkRowColWise(board, i, j) ||
                  checkSquareWise(board, i, j))){
                    System.out.print("i,j: "+i+", "+j+ checkRowColWise(board, i, j)+",  "+checkSquareWise(board, i, j)+"\t");
                    return false;
                }
                
            }
        }
        return true;
    }

    boolean checkRowColWise(char[][] board, int i, int j){
        for(int t =i+1;t< 9;t++){
            if(board[i][j] == board[t][j]) return true;
        }
        for(int t=j+1;t<9;t++){
            if(board[i][j] == board[i][t]) return true;
        }
        return false;

    }

    boolean checkSquareWise(char[][] board, int i, int j){
        int r= 0, c=0;
        if(i/3 < 1){
            r=0;
        }
        else if(i/3 <2){
            r=3;
        }
        else{
            r=6;
        }
        
        if(j/3 <1){
            c=0;
        }else if(j/3<2){
            c=3;
        }else{
            c=6;
        }

        for(int k=0;k<3;k++){
            for(int l=0;l<3;l++){
                int x=k+r, y=l+c;
                if(x !=i && y !=j && board[x][y] == board[i][j]){
                    // System.out.print("\tr,c:"+r+", "+c+" ,x,y: "+x+", "+y+"->"+ board[x][y]+"  i,j:"+i+","+j+"->"+board[i][j]+"\t");
                    return true;
                }
            }
        }
        return false;
    }
}
