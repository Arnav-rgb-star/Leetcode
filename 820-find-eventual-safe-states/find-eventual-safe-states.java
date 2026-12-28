class Solution {
    
    boolean v[];
    boolean pv[];

    boolean dfs(int start,ArrayList<ArrayList<Integer>> g){
        v[start] = true;
        pv[start] = true;

        for(int i:g.get(start)){
            if(!v[i]){    
                if(!dfs(i,g)) return false;
            }
            else if(pv[i]) return false;
        }


        pv[start] = false;
        return true;
    }
    public List<Integer> eventualSafeNodes(int[][] graph) {

        int n = graph.length;
        List<Integer> ans= new ArrayList<>(); 

        ArrayList<ArrayList<Integer>> g = new ArrayList<>() ;

        for(int i=0;i<n;i++) g.add(new ArrayList<>());

        for(int i=0;i<n;i++) {
            for(int j : graph[i]) {
                g.get(i).add(j);
            }
        }
        v = new boolean[n];
        pv = new boolean[n];

        for(int i=0;i<n;i++){
            if(!v[i]) dfs(i,g);
        }

        for(int i=0;i<n;i++){
            if(dfs(i,g)) ans.add(i);
        }
        return ans;
    }
}