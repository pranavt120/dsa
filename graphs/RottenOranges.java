package graphs;

import java.util.*;

public class RottenOranges {
    int[][] dirs = {{-1,0}, {1,0}, {0,-1}, {0,1}};

    public int orangesRotting(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        Deque<int[]> queue = new ArrayDeque<>();

        int fresh = 0;
        int minutes = 0;

        for(int row = 0; row < rows; row++){
            for(int col = 0; col < cols; col++){
                if(grid[row][col] == 2) queue.offer(new int[]{row, col});
                else if(grid[row][col] == 1) fresh++;
            }
        }

        while(!queue.isEmpty() && fresh > 0){
            int size = queue.size();
            for(int i = 0; i < size; i++){
                int[] out = queue.poll();

                for(int[] dir : dirs){
                    int nr = out[0] + dir[0], nc = out[1] + dir[1];
                    if (nr < 0 || nc < 0 || nr >= rows || nc >= cols) continue;
                    if (grid[nr][nc] != 1) continue;        // only fresh oranges rot
                    grid[nr][nc] = 2;                       // rot it (this also acts as "visited")
                    fresh--;
                    queue.offer(new int[]{nr, nc});
                }
            }
             minutes++;
            
        }

            return fresh == 0 ? minutes : -1; 


    }

    public static void main(String[] args) {
        int[][] testCase = new int[][]{{2,1,1},{1,1,0}, {0,1,1}};
        RottenOranges rt = new RottenOranges();
        int minutes = rt.orangesRotting(testCase);
        System.out.println(minutes);

    }


    
}
