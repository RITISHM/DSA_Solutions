class Solution {
    int[] ultimateParent(int[] i, int[][][] parent){
        int row = i[0];
        int col = i[1];
        if(parent[row][col][0] == row && parent[row][col][1] == col) return new int[] {row, col};
        parent[row][col] = ultimateParent(parent[row][col], parent);
        return parent[row][col];
    }

    void union(int[] a, int[] b, int [][][]parent, int[][] rank){
        int[] parentA = ultimateParent(a, parent);
        int[] parentB = ultimateParent(b, parent);

        if(Arrays.equals(parentA, parentB)) return;
        if(rank[parentA[0]][parentA[1]] >= rank[parentB[0]][parentB[1]]){
            rank[parentA[0]][parentA[1]] += rank[parentB[0]][parentB[1]];
            rank[parentB[0]][parentB[1]] = 0;
            parent[parentB[0]][parentB[1]] = new int[] {parentA[0], parentA[1]};
        }
        else{
            rank[parentB[0]][parentB[1]] += rank[parentA[0]][parentA[1]];
            rank[parentA[0]][parentA[1]] = 0;
            parent[parentA[0]][parentA[1]] = new int[] {parentB[0], parentB[1]};
        }
    }

    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][] rank = new int[n][m];
        for(int[] i: rank)
        Arrays.fill(i, 1);
        int [][][] parent = new int[n][m][2];

        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(grid[i][j] == '0') rank[i][j] = 0;
                parent[i][j] = new int[] {i, j};
            }
        }

        int[][] dirs = {{1, 0},{0,1}, {-1, 0}, {0, -1}};

        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(grid[i][j] == '1'){
                    for(int[] dir : dirs){
                        int nr = i + dir[0];
                        int nc = j + dir[1];
                        if(nr < 0 || nr >= n || nc < 0|| nc >= m || grid[nr][nc] == '0') continue;
                        union(new int[]{i,j}, new int[]{nr, nc}, parent, rank);
                    }
                }
            }
        }

        int res = 0;
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(rank[i][j] > 0) res++;
            }
        }
        return res;
    }
}