class Solution {
    int color[];

    boolean dfs(int start,int [][]graph,int c){
        color[start] = c;

        for(int i:graph[start]){
            if(color[i]==-1){
                if(!dfs(i,graph,1-c)) return false;
            }else if(color[i]==color[start]) return false;
        }
        return true;
    }

    public boolean isBipartite(int[][] graph) {

        int n = graph.length;
        color = new int[n+1];
        Arrays.fill(color,-1);

        for(int i=0;i<n;i++){
            if(color[i]==-1){
                if(!dfs(i,graph,0)) return false;
            }
        }
        return true;
    }
}