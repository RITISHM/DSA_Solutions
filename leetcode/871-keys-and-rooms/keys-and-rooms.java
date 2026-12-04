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

        boolean[] visited = new boolean[rooms.size()];

        if(dfs(0, rooms, visited)) return false;

        for(boolean i : visited){
            if (!i) return false;
        }        

        return true;
    }
}