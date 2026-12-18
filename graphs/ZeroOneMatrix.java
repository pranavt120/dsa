package graphs;

import java.util.*;

public class ZeroOneMatrix {

    int[][] dirs = {{-1,0}, {1,0},{0,-1},{0,1}};

    public int[][] updateMatrix(int[][] mat) {
        int rows = mat.length;
        int cols = mat[0].length;

        Deque<int[]> queue = new ArrayDeque<>();

        for(int i = 0; i< rows; i++){
            for(int j = 0; j< cols; j++){
                if(mat[i][j] == 1){
                    queue.offer(new int[]{i,j});
                }
            }
        }

        while(!queue.isEmpty()){
            int size = queue.size();

            for(int k = 0; k< size; k++){
                int[] out = queue.poll();

                for(int[] dir : dirs){
                    int nr = out[0] + dir[0], nc = out[1] + dir[1];
                    if (nr < 0 || nc < 0 || nr >= rows || nc >= cols) continue;
                    if(mat[nr][nc] == 0) break;
                    mat[out[0]][out[1]] += 1;                       
                    queue.offer(new int[]{nr, nc});
                    break;
                   
                }

            }
        }

        

        return mat;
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
