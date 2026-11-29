class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        
        List<List<int[]>> adj = new ArrayList<>();
        for(int i = 0; i <= n; i++){
            adj.add(new ArrayList<>());
        }

        for(int[] edge : times){
            int src = edge[0];
            int target = edge[1];
            int weight = edge[2];
            adj.get(src).add(new int[] {target, weight});
        }

        int[] dist = new int[n+1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;
        dist[0] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        pq.add(new int[] {k, 0});
        boolean[] visited = new boolean[n+1];
        while(!pq.isEmpty()){
            int[] node = pq.poll();
            int u = node[0];
            int weight = node[1];
            if (dist[u] < weight || visited[u]) continue;
            visited[u] = true;
            for(int[] i : adj.get(u)){
                int v = i[0];
                int nextWeight = i[1]+weight;
                if (dist[v] > nextWeight){
                    dist[v] = nextWeight;
                    pq.add(new int[] {v, nextWeight});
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