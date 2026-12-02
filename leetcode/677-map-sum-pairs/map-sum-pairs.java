class MapSum {
    MapSum[] children;
    boolean eow;
    int val;

    public MapSum() {
        children = new MapSum[26];
        val = 0;
    }
    
    public void insert(String key, int val) {
        MapSum curr = this;
        for(char c : key.toCharArray()){
            int idx = c - 'a';
            if(curr.children[idx] == null) curr.children[idx] = new MapSum();
            curr = curr.children[idx];
        }
        curr.eow = true;
        curr.val = val;
    }
    
    public int sum(String prefix) {
        MapSum curr = this;

        for(char c : prefix.toCharArray()){
            int idx = c - 'a';
            if(curr.children[idx] == null) curr.children[idx] = new MapSum();
            curr = curr.children[idx];
        }
        return curr.sumAll();

    }

    public int sumAll(){
        int res = this.val;

        for(MapSum curr : this.children){
            if(curr == null) continue;
            res+=curr.sumAll();
        }
        return res;
    }
}

/**
 * Your MapSum object will be instantiated and called as such:
 * MapSum obj = new MapSum();
 * obj.insert(key,val);
 * int param_2 = obj.sum(prefix);
 */