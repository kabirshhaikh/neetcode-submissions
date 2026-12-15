class Solution {
    public void islandsAndTreasure(int[][] grid) {
        Queue<int[]> q = new ArrayDeque<>();

        //first i will loop over grid and add all positons which has 0:
        for (int row=0; row<grid.length; row++) {
            for (int col=0; col<grid[row].length; col++) {
                if (grid[row][col] == 0) {
                    q.offer(new int[] {row, col});
                }
            }
        }

        int[][] directions = {{1,0}, {-1,0}, {0,-1}, {0,1}};

        //now i will perform bfs:
        while (!q.isEmpty()) {
            int[] popped = q.poll();
            int row = popped[0];
            int col = popped[1];

            //now i will loop over each new direction and check:
            //-> if its not out of bounds
            //-> if its INF then update its distance:
            for (int i=0; i<directions.length; i++) {
                int[] dir = directions[i];
                int newRow = row + dir[0];
                int newCol = col + dir[1];

                //if out of bounds then skip:
                if (newRow < 0 || newRow >= grid.length || newCol < 0 || newCol >= grid[newRow].length) {
                    continue;
                }

                //check if newRow and newCol == INF then update it:
                if (grid[newRow][newCol] == Integer.MAX_VALUE) {
                    grid[newRow][newCol] = grid[row][col] + 1;

                    //then push new positions into q to update the nearest lands position:
                    q.offer(new int[] {newRow, newCol});
                }
            }
        } 
    }
}

// [1,-1 0, 1]
// [1, 1,1, -1]
// [1,-1,1, -1]
// [0,-1,,1, 1]