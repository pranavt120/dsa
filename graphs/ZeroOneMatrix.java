package graphs;

import java.util.*;

public class ZeroOneMatrix {

    int[][] dirs = {{-1,0}, {1,0},{0,-1},{0,1}};

    public int[][] updateMatrix(int[][] mat) {
        int rows = mat.length;
        int cols = mat[0].length;

        int[][] dist = new int[rows][cols];

        Deque<int[]> queue = new ArrayDeque<>();

        for(int row = 0; row<rows; row++){
            for(int col=0; col<cols; col++){
                if(mat[row][col] == 0){
                    dist[row][col] = 0; // adding the sources for multi source bfs
                    queue.offer(new int[]{row, col});
                }else{
                    dist[row][col] = -1; // for not reached yet.
                }
            }
        }

        while(!queue.isEmpty()){
            int[] cell = queue.poll();

            for(int[] d : dirs){
               int nr = cell[0] + d[0], nc = cell[1] + d[1];
                if (nr < 0 || nc < 0 || nr >= rows || nc >= cols) continue;
                if (dist[nr][nc] != -1) continue;     //continue, not break
                dist[nr][nc] = dist[cell[0]][cell[1]] + 1;   // FIX 4: set the NEIGHBOUR
                queue.offer(new int[]{nr, nc});


            }
        }

        
        

        return dist;
    }

    public static void main(String[] args) {
        int[][] test = new int[][]{{0,0,0},{0,1,0},{1,1,1}};
        ZeroOneMatrix zm = new ZeroOneMatrix();
        int[][] updated = zm.updateMatrix(test);


        for(int i = 0; i < updated.length;i++){
            for(int j=0;j<updated[0].length;j++){
                System.out.print(updated[i][j]+",");
            }
           
            System.out.println();
        }
    }
    
}
