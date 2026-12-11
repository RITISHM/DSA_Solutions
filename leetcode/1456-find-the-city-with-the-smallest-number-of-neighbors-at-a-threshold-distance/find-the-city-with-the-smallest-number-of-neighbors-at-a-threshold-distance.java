class Solution {
    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
        List<List<int[]>> adj = new ArrayList<>();
        List<Integer> res = new ArrayList<>();
        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
            res.add(0);
        }

        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];
            adj.get(u).add(new int[] {v, wt});
            adj.get(v).add(new int[] {u, wt});
        }

        for(int src = 0; src < n; src++){
            int[] dist = new int[n];
            Arrays.fill(dist, Integer.MAX_VALUE);
            dist[src] = 0;
            PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
            pq.add(new int[] {src, 0});
            boolean[] visited= new boolean[n];
            while(!pq.isEmpty()){
                int[] curr = pq.poll();
                int u = curr[0];
                int wt = curr[1];
                if(visited[u]) continue;
                visited[u] = true;
                for(int[] next : adj.get(u)){
                    int v = next[0];
                    int vwt = next[1] + wt;
                    if(dist[v] > vwt && vwt <= distanceThreshold){
                        dist[v] = vwt;
                        pq.add(new int[]{v, vwt});
                    }
                }
            }
            int size =0;
            for(int i = 0; i < n; i++){
                if(dist[i] <= distanceThreshold) size++;
            }
            res.set(src, size);

        }
        int min = -1;
        int size = Integer.MAX_VALUE;

        for(int i = 0; i < n; i++){
            int curr = res.get(i);
            if(curr > 0 && curr <= size) {
                size = curr;
                min = i;
            }

        }
        return min;
    }
}