class Solution {
    boolean v[];
    boolean pv[];

    boolean dfs(ArrayList<ArrayList<Integer>> g,int start){

        v[start] = true;
        pv[start] = true;

        for(int i : g.get(start)){
            if(!v[i]){
                if(dfs(g,i)) return true;
            }else if(pv[i]) return true;
        }

        pv[start] = false;
        return false;
    }
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int n = numCourses;

        ArrayList<ArrayList<Integer>> g = new ArrayList<>();

        for(int i=0;i<=n;i++) g.add(new ArrayList<>());

        for(int i=0;i<prerequisites.length;i++){
            g.get(prerequisites[i][0]).add(prerequisites[i][1]);
        }

        v = new boolean[n];
        pv = new boolean [n];

        for(int i=0;i<n;i++){
            if(!v[i]){
                if(dfs(g,i)) return false;
            }
        }
        return true;
    }
}