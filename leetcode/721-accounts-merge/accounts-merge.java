class Solution {
    int ultParent(int child, int[] parent){
        if(child == parent[child]) return child;
        parent[child] = ultParent(parent[child], parent);
        return parent[child];
    }

    void union(int a, int b, int[] parent, int[] size){
        int ap = ultParent(a, parent);
        int bp = ultParent(b, parent);
        if(ap == bp) return ;
        if(size[ap] >= size[bp]){
            size[ap] += size[bp];
            parent[bp] = ap;
            size[bp] = 0;
        }
        else{
            size[bp] += size[ap];
            parent[ap] = bp;
            size[ap] = 0;
        }
    }
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n = accounts.size();
        int parent[] = new int[n];
        int size[] = new int[n];
        for(int i = 0 ; i < n; i ++){
            parent[i] = i;
            size[i] = 1;
        }
        HashMap<String, Integer> map = new HashMap<>();
        for(int j = 0; j < n ; j++){
            List<String> entry = accounts.get(j);
            int k = 0;
            for(int i = 1; i < entry.size() - k; i++){
                String val = entry.get(i);
                if(map.containsKey(val)){ 
                    union(map.get(val), j, parent, size);
                }
                else map.put(val, j);
            }
        }

        HashMap<Integer, TreeSet<String>> r = new HashMap<>();

        for(String key : map.keySet()){

            int p = ultParent(map.get(key), parent);
            r.computeIfAbsent(p, a -> new TreeSet<>()).add(key);
        }

        List<List<String>> res = new ArrayList<>();

        for(int key : r.keySet()){
            List<String> list = new ArrayList<>();
            list.add(accounts.get(key).get(0));
            list.addAll(r.get(key));
            res.add(list);
        }
        return res;
    }
}