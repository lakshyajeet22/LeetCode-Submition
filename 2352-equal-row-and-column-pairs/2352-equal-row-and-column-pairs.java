class Solution {
    public int equalPairs(int[][] grid) {
        int n = grid.length;
        int[][] arr = new int[n][n];

        // Transpose
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                arr[i][j] = grid[j][i];
            }
        }

        int c = 0;

        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                boolean b = true;

                for(int k = 0; k < n; k++){
                    if(grid[i][k] != arr[j][k]){
                        b = false;
                        break;
                    }
                }

                if(b) c++;
            }
        }
        return c;
    }
}