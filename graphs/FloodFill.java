package graphs;

import java.util.Arrays;

public class FloodFill {

      int[][] dirs = {{-1,0}, {1,0}, {0,-1}, {0, 1}};

     public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int rows = image.length; int cols = image[0].length;
      
        boolean[][] visited = new boolean[rows][cols];
        int original = image[sr][sc];

        dfs(sr, sc, image, original,  color, visited);

        return image;

    }

    public void dfs(int sr, int sc, int[][] image,int original, int color, boolean[][] visited){
        visited[sr][sc] = true;
        image[sr][sc] = color;

       for(int[] dir : dirs){
            int nr = sr + dir[0];
            int nc = sc + dir[1];

            if (nr < 0 || nc < 0 || nr >= image.length || nc >= image[0].length) continue; // off grid
            if (image[nr][nc] != original || visited[nr][nc]) continue;   

            dfs(nr, nc, image,original,  color , visited);
        }

    }

    public static void main(String[] args) {
        int[][] image = new int[][]{{1, 1, 1}, {1, 1, 0}, {1, 0, 1}};
        int sr = 1;
        int sc = 1;
        int color = 2;

        FloodFill ff = new FloodFill();
        ff.floodFill(image, sr, sc, color);

        System.out.println(Arrays.deepToString(image));
    }
    
}
