class Solution {
    class Node {
        int node;
        double wt;

        public Node(int node, double wt) {
            this.node = node;
            this.wt = wt;
        }

    }

    public double maxProbability(int n, int[][] edges, double[] succProb, int start_node, int end_node) {
        List<List<Node>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++)
            adj.add(new ArrayList<>());
        int j = 0;
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            Node n1 = new Node(v, succProb[j]);
            Node n2 = new Node(u, succProb[j++]);
            adj.get(u).add(n1);
            adj.get(v).add(n2);
        }

        double[] dist = new double[n];
        Arrays.fill(dist, Double.MIN_VALUE);
        dist[start_node] = 1;

        PriorityQueue<Node> pq = new PriorityQueue<>((Node a, Node b) -> Double.compare(b.wt, a.wt));

        pq.add(new Node(start_node, 1));
        boolean[] visited = new boolean[n];
        while (!pq.isEmpty()) {
            Node curr = pq.poll();
            int v = curr.node;
            double wt = curr.wt;
            if(curr.node == end_node) return curr.wt;
            if (visited[v])
                continue;
            visited[v] = true;
            for (Node next : adj.get(v)) {
                if (dist[next.node] < next.wt * wt) {

                    dist[next.node] = next.wt * wt;

                    Node item = new Node(next.node, dist[next.node]);
                    pq.add(item);
                }
            }
        }

        return dist[end_node] == Double.MIN_VALUE ? 0 : dist[end_node];
    }
}