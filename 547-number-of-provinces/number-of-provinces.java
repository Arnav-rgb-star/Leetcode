class Solution {
    boolean visited[];

    void dfs(ArrayList<ArrayList<Integer>> graph,int start,Deque<Integer> stack){
        stack.addLast(start);
        
        while(!stack.isEmpty()){
            int node = stack.removeLast();

            if(visited[node]) continue;
            System.out.println(node);

            visited[node] = true;
            
            for(int neigh : graph.get(node)){
                if(!visited[neigh]){
                    stack.addLast(neigh);
                }
            }
        }
        return ;
    }

    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;

        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        for(int i=0;i<n;i++){
            graph.add(new ArrayList<>());

            for(int j=0;j<n;j++){
                if(isConnected[i][j]==1){
                    graph.get(i).add(j);
                }
            }
        }

        visited = new boolean[n];
        int cnt=0;
        for(int i=0;i<n;i++){
            if(!visited[i]){
                ++cnt;
                Deque<Integer> stack = new ArrayDeque<>();
                dfs(graph,i,stack);
            }
        }

        return cnt;
    }
}