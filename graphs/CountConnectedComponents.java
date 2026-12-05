package graphs;

import java.util.*;

public class CountConnectedComponents {
    

    public static int countConnectedComponents(int source, int nodes, List<List<Integer>> edges){
        List<List<Integer>> adjList = new ArrayList<>();
        boolean[] visited = new boolean[nodes];
        int count = 0;

        for(int i = 0; i<=nodes; i++){
            adjList.add(new ArrayList<>());
        }

        for(List<Integer> edge : edges){
            adjList.get(edge.get(0)).add(edge.get(1));
            adjList.get(edge.get(1)).add(edge.get(0));
        }


        for (int i = 0; i < nodes; i++) {
            if (!visited[i]) {
                count++;
                dfs(i, adjList, visited);
            }
}

        return count;

    }

    private static void dfs(int node, List<List<Integer>> adjList, boolean[] visited){
        visited[node] = true;

        List<Integer> neighbours = adjList.get(node);
        for(Integer n : neighbours){
            if(!visited[n]){
                dfs(n,adjList, visited);
            }
        }
    }

    public static void main(){
        List<List<Integer>> list = List.of(
            List.of(0,1),
            List.of(0,2),
            List.of(1,3),
            List.of(2,3),
            List.of(4,5)
        );

        int count = CountConnectedComponents.countConnectedComponents(0, 7, list);
        System.out.println(count);
    }
}
