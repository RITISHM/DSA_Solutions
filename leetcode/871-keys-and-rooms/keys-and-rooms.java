class Solution {
    public boolean dfs(int curr, List<List<Integer>> adjList, boolean[] visited){
        if(visited[curr]) return false;

        visited[curr] = true;
   
        for(int next : adjList.get(curr)){
            if(dfs(next, adjList, visited)) return true;
        }

        return false;
    }
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int nodes = rooms.size();

        List<List<Integer>> adjList = new ArrayList<>();
        for(int i = 0; i < nodes; i++){
            adjList.add(new ArrayList<>());
            for(int j : rooms.get(i)){
                if(i == j) continue;
                adjList.get(i).add(j);
            }
        }

        boolean[] visited = new boolean[nodes];

        if(dfs(0, adjList, visited)) return false;

        for(boolean i : visited){
            if (!i) return false;
        }        

        return true;
    }
}