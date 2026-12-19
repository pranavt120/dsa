package graphs;

import java.util.ArrayList;
import java.util.List;

public class PacificAtlanticWaterflow {

    int[][] dirs = { { -1, 0 }, { 1, 0 }, { 0, -1 }, { 0, 1 } };

    public List<List<Integer>> pacificAtlantic(int[][] heights) {

        int rows = heights.length;
        int cols = heights[0].length;

        List<List<Integer>> result = new ArrayList<>();

        for(int r = 0; r < rows; r++){
            dfs(heights, r, 0, result);
            dfs(heights, r, cols - 1, result);
        }

        for(){}

        return result;
        
    }

    public void dfs(int[][] heights, int r, int c, List<List<Integer>> result) {
        
    }

}
