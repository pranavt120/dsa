package graphs;

import java.util.*;

public class SmallestNumberOfEdges {
    
    public static int findSmallestNumberOfEdges(int nodes, int source, List<List<Integer>> edges, int destination){
        List<List<Integer>> adjList = new ArrayList<>();
        int[] dist = new int[nodes];
        Arrays.fill(dist, -1);

        for(int i = 0; i <= nodes; i++){
            adjList.add(new ArrayList<>());
        }

        // prepare adjList
        for(List<Integer> edge: edges){
            adjList.get(edge.get(0)).add(edge.get(1));
            adjList.get(edge.get(1)).add(edge.get(0));
        }

        bfs(source, adjList, destination, dist);

        return dist[destination];
    }

    public static void bfs(int source, List<List<Integer>> adjList, int destination, int[] dist){
        Deque<Integer> queue = new ArrayDeque<>();
        queue.add(source);
        dist[source] = 0;

        while(!queue.isEmpty()){
            Integer out = queue.poll();
            List<Integer> nei = adjList.get(out);
            for(Integer n : nei){
                if(dist[n] == -1){
                    queue.add(n);
                    dist[n] = dist[out] + 1;
                }
                
            }
        }
    }

    public static void main(){
        List<List<Integer>> t1 = List.of(
            List.of(0, 1),
            List.of(0, 2),
            List.of(1, 3),
            List.of(2, 3),
            List.of(3, 4)
        );

        List<List<Integer>> t2 = List.of(
            List.of(0, 1),
            List.of(0, 3),
            List.of(1, 3),
            List.of(3, 4)
        );


        int result = SmallestNumberOfEdges.findSmallestNumberOfEdges(5, 0, t2, 4);
        System.out.println(result);
    }
}
