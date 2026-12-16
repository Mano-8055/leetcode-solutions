import java.util.ArrayList;
import java.util.List;

class Solution {
    public int[][] findFarmland(int[][] land) {
        int rows = land.length;
        int cols = land[0].length;
        List<int[]> groups = new ArrayList<>();

        for (int r1 = 0; r1 < rows; r1++) {
            for (int c1 = 0; c1 < cols; c1++) {
                if (land[r1][c1] == 1) {
                    int r2 = r1;
                    int c2 = c1;

                    // Expand down to find the bottom edge of the rectangle
                    while (r2 + 1 < rows && land[r2 + 1][c1] == 1) {
                        r2++;
                    }

                    // Expand right to find the right edge of the rectangle
                    while (c2 + 1 < cols && land[r1][c2 + 1] == 1) {
                        c2++;
                    }

                    // Mark the entire rectangle as 0 so it isn't counted again
                    for (int i = r1; i <= r2; i++) {
                        for (int j = c1; j <= c2; j++) {
                            land[i][j] = 0;
                        }
                    }

                    groups.add(new int[] { r1, c1, r2, c2 });
                }
            }
        }

        return groups.toArray(new int[groups.size()][]);
    }
}