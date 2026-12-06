package graphs;

import java.util.*;

public class AdjMatrix {

    public static int[][] createAdjMatrix(int[][] edges, int nodes) {
        int[][] matrix = new int[nodes][nodes];

        for(int[] edge : edges){
            matrix[edge[0]][edge[1]] = 1;
            matrix[edge[1]][edge[0]] = 1;
        }

        return matrix;
    
    }

    public static void printAdjMatrix(int[][] adjMatrix){
        for(int[] row : adjMatrix){
            System.out.print("|");
            for(int edge : row){
                System.out.print(edge + ",");
            }
            System.out.print("|");
            System.out.println();
        }
    }

    
    public static void dfs(int node, int[][] adjMatrix, boolean[] visited){
        visited[node] = true;
        System.out.println(node);

        for(int i = 0; i < adjMatrix.length; i++){
            if(adjMatrix[node][i] == 1 && !visited[i]){
                dfs(i, adjMatrix, visited);
            }
        }
    }

    public static void bfs(int node, int[][] matrix, boolean[] visited){
        Deque<Integer> queue = new ArrayDeque<>();
        queue.add(node);
        visited[node] = true;

        while(!queue.isEmpty()){
            Integer out = queue.poll();
            System.out.println(out);

            for (int j = 0; j < matrix[out].length; j++) {
                if (matrix[out][j] == 1 && !visited[j]) {
                    visited[j] = true;
                    queue.add(j);
                }
}
        }
        
    }



    public static void main(){
        int[][] edgeList = {{0,1}, {0,2}, {1,3}, {2,3}, {4,5}};
            
        int[][] adjMatrix = AdjMatrix.createAdjMatrix(edgeList, 6);
        // AdjMatrix.printAdjMatrix(adjMatrix);

        boolean[] visited = new boolean[6];
        // AdjMatrix.dfs(0, adjMatrix, visited);
        System.out.println();
        AdjMatrix.bfs(0, adjMatrix, visited);
    }

    
}
