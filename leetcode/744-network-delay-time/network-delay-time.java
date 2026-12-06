class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        
        int[] dist = new int[n+1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;
    
        for(int i = 0; i < n-1; i++){
            for (int[] edge : times){
                int u = edge[0];
                int v = edge[1];
                int wt = edge[2];
                if(dist[u] != Integer.MAX_VALUE && dist[u] + wt < dist[v]){
                    dist[v] = dist[u] + wt;
                }
            }
        }     

        int res = Integer.MIN_VALUE;
        for (int i = 1; i <= n; i++){
            res = Math.max(res, dist[i]);
        }
        
        res = res == Integer.MAX_VALUE ? -1 : res; 
        return res;
    }
}