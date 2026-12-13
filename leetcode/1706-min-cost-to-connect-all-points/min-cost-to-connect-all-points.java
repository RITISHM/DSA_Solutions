class Solution {
    int manhattanDist(int[] a, int[] b){
        return Math.abs(a[0] - b[0]) + Math.abs(a[1] - b[1]);
    }

    int findParent(int i, int[] parent){
        if(parent[i] == i) return i; 
        parent[i] = findParent(parent[i], parent);
        return parent[i];
    }
 
    boolean union(int a, int b, int[] parent, int[] size){
        int parentA = findParent(a, parent);
        int parentB = findParent(b, parent);
        if(parentA == parentB) return false;
        if(size[parentA] >= size[parentB]) {
            parent[parentB] = parentA;
            size[parentA] += size[parentB];
            size[parentB] = 0;
            
        }
        else{
            parent[parentA] = parentB;
            size[parentB] += size[parentA];
            size[parentA] = 0;
        }
        return true;
    }
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        List<int[]> edges = new ArrayList<>();
        int parent[] = new int[n];
        int size[] = new  int[n];

        for(int i = 0; i < n; i++){
            for(int j = i; j < n; j++){
                if(i == j) continue;
                int dist = manhattanDist(points[i],points[j]);
                edges.add(new int[] {i, j, dist});
            }

            parent[i] = i;
            size[i] = 1;
        }

        edges.sort((a, b) -> a[2] - b[2]);
        int sum = 0;
        int vis = 0;
        for(int edge[] : edges){
            int a = edge[0];
            int b = edge[1];
            int wt = edge[2];
            if(union(a, b, parent, size)){
                sum += wt;
                vis++;
            }
            if(vis == n -1) break;
        }

        
        return sum ; 
      
    }
}