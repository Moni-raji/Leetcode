class Solution {
    public int[][] onesMinusZeros(int[][] grid) {
        int r=grid.length;
        int c=grid[0].length;
        int oneRow[]=new int[r];
        int oneCol[]=new int[c];
        int zeroRow[]=new int[r];
        int zeroCol[]=new int[c];
        for(int i=0;i<r;i++){
            int a=0;
            for(int j=0;j<c;j++){
                if(grid[i][j]==0) a++;
            }
            zeroRow[i]=a;
            oneRow[i]=c-a;
        }
        for(int i=0;i<c;i++){
            int b=0;
            for(int j=0;j<r;j++){
                if(grid[j][i]==0) b++;
            }
            zeroCol[i]=b;
            oneCol[i]=r-b;
        }
        int diff[][]=new int[r][c];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                int d=oneRow[i]+oneCol[j]-zeroRow[i]-zeroCol[j];
                diff[i][j]=d;
            }
        }
        return diff;
    }
}