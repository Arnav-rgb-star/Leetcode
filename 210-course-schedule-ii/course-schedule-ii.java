class Solution {
    int n;
    int in[];

    boolean bfs(ArrayList<ArrayList<Integer>> g,ArrayList<Integer> ans){
        
        int cnt=0;
        Deque<Integer> q = new ArrayDeque<>();

        for(int i=0;i<n;i++){
            if(in[i]==0) q.offer(i);
        }

        while(!q.isEmpty()){
            int node = q.poll();
            ++cnt;
            ans.add(node);

            for(int i:g.get(node)){

                in[i]--;
                if(in[i]==0) q.offer(i);
            }

        }
        return cnt==n;
    }

    public int[] findOrder(int numCourses, int[][] prerequisites) {
        n = numCourses;

        ArrayList<ArrayList<Integer>> g = new ArrayList<>();
        ArrayList<Integer> ans = new ArrayList<>();

        for(int i=0;i<=n;i++) g.add(new ArrayList<>());
        in = new int[n];

        for(int i=0;i<prerequisites.length;i++){
            g.get(prerequisites[i][1]).add(prerequisites[i][0]);
            in[prerequisites[i][0]]++;
        }

        if(!bfs(g,ans)) return new int[]{};
        
        int a[] = new int[n];
        for(int i=0;i<n;i++) a[i]=ans.get(i);

        return a;
        
    }
}