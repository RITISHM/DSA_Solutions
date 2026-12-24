class Solution {
    int ultParent(int child, int[] parent){
        if (child == parent[child]) return child;
        parent[child] = ultParent(parent[child], parent);
        return parent[child];
    }

    void union(int a, int b, int[] parent, int[] size){
        int ua = ultParent(a, parent);
        int ub = ultParent(b, parent);
        if(ua == ub) return;
        if(size[ua]>= size[ub]){
            size[ua] += size[ub];
            parent[ub] = ua;
            size[ub] =0;
        }
        else{
            size[ub] += size[ua];
            parent[ua] = ub;
            size[ua] =0;
        }
    }
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        int[] parent = new int[n];
        int[] size = new int[n];

        for(int i =0; i < n; i++){
            parent[i] = i;
            size[i] = 1;
        }

        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                if(i == j) continue;
                if(isConnected[i][j] == 1)
                union(i, j, parent, size);
            }
        }

        int res = 0;
        for(int i : size){
            if(i > 0)res++;
        }
        return res;
    }
}