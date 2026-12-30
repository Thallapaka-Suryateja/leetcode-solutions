class Solution {
    int count=0;
    public int totalNQueens(int n) {
        int[][] chess = new int[n][n];
        solve(chess,0,n);
        return count;
    }
    public boolean isSafe(int[][] chess,int row,int col,int n){
        for(int i=0;i<row;i++){
            if(chess[i][col]==1){
                return false;
            }
        }
        for(int i=row-1,j=col-1;i>=0 && j>=0;i--,j--){
            if(chess[i][j]==1){
                return false;
            }
        }
        for(int i=row-1,j=col+1;i>=0 && j<n;i--,j++){
            if(chess[i][j]==1){
                return false;
            }
        }
        return true;
    }
    public void solve(int[][] chess,int row,int n){
        if(row==n){
            count++;
            return;
        }
        for(int col=0;col<n;col++){
            if(isSafe(chess,row,col,n)){
            chess[row][col]=1;

            solve(chess,row+1,n);

            chess[row][col]=0;
            }
          
        }
    }
}