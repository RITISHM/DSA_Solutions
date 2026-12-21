class Solution {
    int ultimateParent(int child, int[] parent){
        if(parent[child] == child) return child;
        parent[child] = ultimateParent(parent[child], parent);
        return parent[child];
    }

    void union(int a, int b, int[] parent, int[] size){
        int pa = ultimateParent(a, parent);
        int pb = ultimateParent(b, parent);

        if(pa == pb) return;

        if(size[pa] >= size[pb]){
            size[pa] += size[pb];
            parent[pb] = pa;
            size[pb] = 0;
        }
        else{
            size[pb] += size[pa];
            parent[pa] = pb;
            size[pa] = 0;
        }
    }

    public int makeConnected(int n, int[][] connections) {
        if(connections.length < n - 1) return -1;
        int parent[] = new int[n];
        int size[] = new int[n];
        for(int i = 0; i < n; i++){
            parent[i] = i;
            size[i] = 1;
        }

        for(int[] conn : connections){
            int a = conn[1];
            int b = conn[0];
            union(a, b, parent, size);
        }

        int res = 0;
        
        for(int i = 0; i < n; i++){
            if(parent[i] == i) res++;
        }

        return res-1;
    }
}