class Solution {

    public void bfs(Queue<int[]> q, boolean canThrow[][][], int[][] heights, int ocean){
        int rows = heights.length;
        int cols= heights[0].length;
        boolean[][] visited = new boolean[rows][cols];
        int[][] dirs = new int[][]{{0,1},{1,0},{-1,0},{0,-1}};

        while(!q.isEmpty()){
            int[] curr = q.poll();
            int currRow = curr[0];
            int currCol = curr[1];
            canThrow[currRow][currCol][ocean] = true;
            visited[currRow][currCol] = true;
            for(int[] dir : dirs){
                int nRow = currRow + dir[0];
                int nCol = currCol + dir[1];
                if(nRow < 0 || nRow >= rows || nCol < 0 || nCol >= cols || visited[nRow][nCol] || heights[currRow][currCol] > heights[nRow][nCol]) continue;

                q.add(new int[]{nRow, nCol});
            } 
            
        }
    }

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int rows = heights.length;
        int cols= heights[0].length;
        boolean[][] visited = new boolean[rows][cols];
        boolean[][][] canThrow = new boolean[rows][cols][2];

        Queue<int[]> q = new LinkedList<>();

        for(int col = 0; col < cols; col++) q.add(new int[]{0, col});
        for(int row = 0; row < rows; row++) q.add(new int[]{row, 0});
        bfs(q, canThrow, heights, 0);

        for(int col = 0; col < cols; col++) q.add(new int[]{rows-1, col});
        for(int row = 0; row < rows; row++) q.add(new int[]{row, cols - 1});
        bfs(q, canThrow, heights, 1);     

        List<List<Integer>> res = new ArrayList<>();
        for(int row = 0; row < rows; row++){
            for(int col = 0; col < cols; col++){
                if(canThrow[row][col][0] && canThrow[row][col][1])res.add(List.of(row,col));
            }
        }
        

        return res;
    }
}