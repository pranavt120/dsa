package graphs;

public class NumberOfIslands {

    int[][] dirs = {{-1,0}, {1,0}, {0, -1}, {0,1}};
    
    public int numIslands(char[][] grid) {
        int count = 0;
        int rows = grid.length;
        int columns = grid[0].length;
        boolean[][] visited = new boolean[rows][columns];

        for(int i = 0; i < rows; i++){
            for(int j = 0; j < columns; j++){
                if(!visited[i][j] && grid[i][j] == '1'){
                    count++;
                    dfs(i, j, grid, visited);
                }

            }
        }
        
        return count;
    }

    public void dfs(int sr, int sc, char[][] grid, boolean[][] visited){
        visited[sr][sc] = true;

        for(int[] dir : dirs){
            int nr = sr + dir[0];
            int nc = sc + dir[1];

            if(nr < 0 || nc < 0 || nr >= grid.length || nc >= grid[0].length) continue;
            if(visited[nr][nc] || grid[nr][nc] != '1') continue;
            

            dfs(nr, nc, grid, visited);

        }
    }

    public static void main(String[] args) {
        char[][] grid = new char[][]{{'1', '1', '1', '1', '0'}, {'1', '1', '0', '1', '0'}, {'1', '1', '0', '0', '0'}, {'0', '0', '0', '0', '0'}};
        char[][] grid2 = new char[][]{{'1', '1', '0', '0', '0'}, {'1', '1', '0', '0', '0'}, {'0', '0', '1', '0', '0'}, {'0', '0', '0', '1', '1'}};
        NumberOfIslands nom = new NumberOfIslands();
        int count = nom.numIslands(grid2);
        System.out.println(count);
    }
}
