class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int n = mat.length;
        int m = mat[0].length;

        Deque<int[]> dq = new ArrayDeque<>();

        int dist[][] = new int[n][m];

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(mat[i][j]==0) dq.offer(new int[]{i,j});
            }
        }

        while(!dq.isEmpty()){
            int cell[] = dq.pop();

            int i = cell[0];
            int j = cell[1];

            if(i>0 && mat[i-1][j]==1){
                mat[i-1][j] = -1;
                dist[i-1][j] = 1+dist[i][j];
                dq.offer(new int[]{i-1,j});
            }
            if(j>0 && mat[i][j-1]==1){
                mat[i][j-1] = -1;
                dist[i][j-1] = 1+dist[i][j];
                dq.offer(new int[]{i,j-1});
            }

            if(i<n-1 && mat[i+1][j]==1){
                mat[i+1][j] = -1;
                dist[i+1][j] = 1+dist[i][j];
                dq.offer(new int[]{i+1,j});
            }

            if(j<m-1 && mat[i][j+1]==1){
                mat[i][j+1] = -1;
                dist[i][j+1] = 1+dist[i][j];
                dq.offer(new int[]{i,j+1});
            }
        }
        return dist;
    }
}