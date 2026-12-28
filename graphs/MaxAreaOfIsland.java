package graphs;

import java.util.*;

public class MaxAreaOfIsland {

    int[][] dirs = {{-1,0}, {1,0}, {0,-1}, {0,1}};

    public int maxAreaOfIsland(int[][] grid) {
        int maxArea = 0;
        int rows = grid.length; int cols = grid[0].length;
        boolean[][] visited = new boolean[rows][cols];

        for(int row = 0; row < rows; row++){
            for(int col = 0;  col < cols; col ++){
                if(grid[row][col] == 1 && !visited[row][col]){
                maxArea = Math.max(maxArea, bfs(row, col, grid, visited));

                }
            }
        }
        return maxArea;
    }

    public int bfs(int sr, int sc, int[][] grid, boolean[][] visited){
        Deque<int[]> queue = new ArrayDeque<>();
        int size = 0;

        queue.offer(new int[]{sr, sc});
        visited[sr][sc] = true;

       

        while(!queue.isEmpty()){
            int[] out = queue.poll();
            size++;

             for(int[] dir : dirs){
                int nr = out[0] + dir[0];
                int nc = out[1] + dir[1];

                if (nr < 0 || nc < 0 || nr >= grid.length || nc >= grid[0].length) continue;
                if (visited[nr][nc] || grid[nr][nc] != 1) continue;

                visited[nr][nc] = true;
                queue.offer(new int[]{nr, nc});
            }
        }

        return size;
    }
}
