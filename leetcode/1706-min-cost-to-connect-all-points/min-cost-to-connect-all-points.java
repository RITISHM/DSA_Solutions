class Solution {
    int manhattanDist(int[] a, int[] b){
        return Math.abs(a[0] - b[0]) + Math.abs(a[1] - b[1]);
    }
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        int [][] dist = new int[n][n];
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                if(i == j) break;
                int ret = manhattanDist(points[i],points[j]);
                dist[i][j] = ret;
                dist[j][i] = ret;
            }
        }
        boolean[] vis = new boolean[n];

        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)-> a[0] - b[0]);

        pq.add(new int[] {0, 0});
        int sum = 0;

        while(!pq.isEmpty()){
            int[] edge = pq.poll();
            int wt = edge[0];
            int u = edge[1];
            if(vis[u]) continue;
            vis[u] = true;
            sum+=wt;
            for(int i = 0; i < n; i++){
                if(i == u || vis[i]) continue;
                pq.add(new int[] {dist[u][i], i});
            }
        }

        return sum;
    }
}