class Solution {
    public int[][] findFarmland(int[][] land) {
        //ok, the hints are pretty useless since i already figured we have to use 
        //some kind of bfs or dfs, just stuck at the implementation
        //i had to take help from deepseek to check the correct implementation in code
        //i dont remember how to do dfs
        int m = land.length;
        int n = land[0].length;
        List<int[]> groups = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                // Check if (i, j) is the top-left corner of a farmland group
                if (land[i][j] == 1
                        && (i == 0 || land[i - 1][j] == 0)
                        && (j == 0 || land[i][j - 1] == 0)) {

                    int r2 = i;
                    int c2 = j;

                    // Find bottom row of this rectangle
                    while (r2 + 1 < m && land[r2 + 1][j] == 1) {
                        r2++;
                    }

                    // Find rightmost column of this rectangle
                    while (c2 + 1 < n && land[i][c2 + 1] == 1) {
                        c2++;
                    }

                    groups.add(new int[]{i, j, r2, c2});
                }
            }
        }
        return groups.toArray(new int[0][]);
    }
}
