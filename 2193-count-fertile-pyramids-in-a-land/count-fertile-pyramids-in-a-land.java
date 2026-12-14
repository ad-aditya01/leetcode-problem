class Solution {
    private int countNormalPyramids(int[][] grid) {

        int m=grid.length;
        int n=grid[0].length;

        int[][] dp=new int[m][n];

        int count=0;
        for(int i=m-1;i>=0;i--){
            for(int j=0;j<n;j++){
                if(grid[i][j]==0){
                    dp[i][j]=0;
                }
                else if(i==m-1){
                    dp[i][j]=1;
                }else{
                    int left=(j>0) ? dp[i+1][j-1]:0;
                    int middle=dp[i+1][j];
                    int right=(j<n-1)? dp[i+1][j+1]:0;

                    dp[i][j]=1+Math.min(left,Math.min(middle,right));
                }
                count+=Math.max(0,dp[i][j]-1);
            }
        }
        return count;
        
    }
    public int countPyramids(int[][] grid){
         int m=grid.length;
        int n=grid[0].length;

        int normal=countNormalPyramids(grid);
        int[][] reversed=new int[m][n];

        for(int i=0;i<m;i++){
            reversed[i]=grid[m-1-i].clone();
        }
        int inverse=countNormalPyramids(reversed);
        return normal+inverse;
    }
}