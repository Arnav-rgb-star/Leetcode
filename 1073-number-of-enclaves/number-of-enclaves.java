class Solution {
    boolean visited[][];

    void dfs(int a[][],int r,int c){
        int m = a.length;
        int n = a[0].length;
        int cnt=0;

        if(r<0 || c<0 || r>=m || c>=n || visited[r][c] || a[r][c]==0) return ;

        visited[r][c] = true;

        dfs(a,r+1,c);
        dfs(a,r-1,c);
        dfs(a,r,c+1);
        dfs(a,r,c-1);

    }
    public int numEnclaves(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        visited = new boolean[grid.length][grid[0].length];

        int cnt=0;

        for(int i=0;i<m;i+=Math.max(1,m-1)){
            for(int j=0;j<n;j++){
                if(!visited[i][j] && grid[i][j]!=0) dfs(grid,i,j);
            }   
        }

        for(int i=0;i<n;i+=Math.max(1,n-1)){
            for(int j=0;j<m;j++){
                if(!visited[j][i] && grid[j][i]!=0) dfs(grid,j,i);
            }
        }

        for(int i=1;i<m-1;i++){
            for(int j=1;j<n-1;j++){
                if(!visited[i][j] && grid[i][j]==1){
                    ++cnt;
                    visited[i][j]=true;
                }
            }
        }
        return cnt;
    }
}