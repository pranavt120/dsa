package graphs;

import java.util.*;

class AdjacenyList {

    public AdjacenyList(){}

    public static List<List<Integer>> convertToAdjacencyList(List<List<Integer>> eList, boolean directed){
        int maxNode = 0;
        for(List<Integer> edge : eList){
            maxNode = Math.max(maxNode, Math.max(edge.get(0), edge.get(1)));
        }

        List<List<Integer>> adjList = new ArrayList<>();
        for(int i = 0; i <= maxNode; i++){
            adjList.add(new ArrayList<>());
        }

        for(List<Integer> edge: eList){
            adjList.get(edge.get(0)).add(edge.get(1));
            if(!directed){
                adjList.get(edge.get(1)).add(edge.get(0));
            }
        }

        return adjList;
    }

    public static void printAdjacencyList(List<List<Integer>> adjList){
        for(int i = 0; i < adjList.size(); i++){
            System.out.println(i + " -> " + adjList.get(i));
        }
    }

    public static void dfs(List<List<Integer>> adjList){
        boolean[] visited = new boolean[adjList.size()];
        for(int i = 0; i < adjList.size(); i++){
            if(!visited[i]){
                recurseDfs(i, adjList, visited);
            }
        }
    }

    private static void recurseDfs(int node, List<List<Integer>> adjList, boolean[] visited){
        visited[node] = true;
        System.out.println(node);
        for(int neighbor : adjList.get(node)){
            if(!visited[neighbor]){
                recurseDfs(neighbor, adjList, visited);
            }
        }
    }

    public static void bfs(List<List<Integer>> adjList){
        boolean[] visited = new boolean[adjList.size()];
        Deque<Integer> queue = new ArrayDeque<>();

        queue.add(0);
        visited[0] = true;
        while(!queue.isEmpty()){

            // take out first element
            Integer out = queue.poll();
            System.out.println(out);
            List<Integer> neighbours = adjList.get(out);
            for(int i : neighbours){
                if(!visited[i]){
                    queue.add(i);
                    visited[i] = true;

                }
            }

        }
    }

}


class main {

    public static void main(){
    List<List<Integer>> edgeList = List.of(
            List.of(0, 1),
            List.of(0, 2),
            List.of(1,3),
            List.of(2,3),
            List.of(4,5)
        );

        List<List<Integer>> adjList = AdjacenyList.convertToAdjacencyList(edgeList, false);
        // AdjacenyList.printAdjacencyList(adjList);
        //  AdjacenyList.dfs(adjList);
        AdjacenyList.bfs(adjList);
    }
}