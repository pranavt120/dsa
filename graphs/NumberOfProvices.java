package graphs;

import java.util.*;

public class NumberOfProvices {
    public int findCircleNum(int[][] isConnected) {
        int count = 0;
        boolean[] visited = new boolean[isConnected.length];

        for(int i = 0; i < isConnected.length; i++){
            if(!visited[i]){
                bfs(i, isConnected, visited);
                count += 1;
            }
            
        }
        
        return count;
    }

    public void bfs(int source, int[][] matrix, boolean[] visited){

        Deque<Integer> queue = new ArrayDeque<>();

        queue.offer(source);
        visited[source] = true;

        while(!queue.isEmpty()){
            Integer out = queue.poll();

            for(int j = 0; j < matrix.length; j++){
                if(matrix[out][j] == 1 && !visited[j]){
                    visited[j] = true;
                    queue.offer(j);
                }
            }
        }

    }

    public static void main(){
        int[][] matrix = {{1,0,0, 1}, {0,1,1,0}, {0,1,1,1}, {1,0,1,1}};
        NumberOfProvices nup = new NumberOfProvices();

        int count = nup.findCircleNum(matrix);
        System.out.println(count);
    }
}
