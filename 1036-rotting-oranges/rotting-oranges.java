class Solution {
    public int orangesRotting(int[][] grid) {
        int fresh=0;
        int t=0;
        int n = grid.length;
        int m = grid[0].length;

        Deque<int[]> p = new ArrayDeque<>();
        
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==1) ++fresh;
                if(grid[i][j]==2) p.offer(new int[]{i,j,0}); 
            }
        }

        while(!p.isEmpty()){
            int cell[] = p.pop();
            int i = cell[0];
            int j = cell[1];
            t = cell[2];

            if(i>0 && grid[i-1][j]==1){
                --fresh;
                grid[i-1][j]=2;
                p.offer(new int[]{i-1,j,cell[2]+1});
            }

            if(j>0 && grid[i][j-1]==1){
                --fresh;
                grid[i][j-1]=2;
                p.offer(new int[]{i,j-1,cell[2]+1});
            }
            if(i<n-1 && grid[i+1][j]==1){
                --fresh;
                grid[i+1][j]=2;
                p.offer(new int[]{i+1,j,cell[2]+1});
            }
            if(j<m-1 && grid[i][j+1]==1){
                --fresh;
                grid[i][j+1]=2;
                p.offer(new int[]{i,j+1,cell[2]+1});
            }
        }
        return (fresh==0)?t:-1;
    }
}