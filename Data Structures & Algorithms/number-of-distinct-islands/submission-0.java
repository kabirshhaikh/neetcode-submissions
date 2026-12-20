class Solution {
    public int numDistinctIslands(int[][] grid) {
        HashSet<String> set = new HashSet<>();
        boolean[][] visited = new boolean[grid.length][grid[0].length];

        for (int row=0; row<grid.length; row++) {
            for (int col=0; col<grid[row].length; col++) {
                if (grid[row][col] == 1 && !visited[row][col]) {
                    int baseRow = row;
                    int baseCol = col;
                    StringBuilder sb = new StringBuilder();
                    dfs(row, col, visited, baseRow, baseCol, grid, sb);
                    set.add(sb.toString());
                }
            }
        }

        return set.size();
    }

    //now here i will write my dfs recursion logic which has a return type of void:
    public void dfs(int row, int col, boolean[][] visited, int baseRow, int baseCol, int[][] grid, StringBuilder sb) {
        //first base case: if row or col out of bounds then return:
        if (row < 0 || row >= grid.length || col < 0 || col >= grid[row].length) {
            return;
        }

        //second base case: if current cell not equal to 1 OR if already visited then return:
        if (grid[row][col] != 1 || visited[row][col]) {
            return;
        }

        //mark current cell as visited:
        visited[row][col] = true;

        //add current cells coordinates in into sb:
        sb.append(row-baseRow).append(",").append(col - baseCol).append(";");

        //now explore all four directions:
        dfs(row - 1, col, visited, baseRow, baseCol, grid, sb);
        dfs(row + 1, col, visited, baseRow, baseCol, grid, sb);
        dfs(row, col - 1, visited, baseRow, baseCol, grid, sb);
        dfs(row, col + 1, visited, baseRow, baseCol, grid, sb);
    }
}
