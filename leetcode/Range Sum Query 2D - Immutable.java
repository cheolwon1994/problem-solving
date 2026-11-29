class NumMatrix {
    int[][] rectangleSum;
    int row, col;

    public NumMatrix(int[][] matrix) {
        row = matrix.length;
        col = matrix[0].length;
        rectangleSum = new int[row][col];

        //rowSum
        for(int i=0;i<row;i++){
            int sum = 0;
            for(int j=0;j<col;j++){
                int val = matrix[i][j];
                if(i==0) {
                    rectangleSum[i][j] = sum + val;
                } else {
                    rectangleSum[i][j] = rectangleSum[i-1][j]+val+sum;
                }
                sum+=val;
            }
        }
    }

    public int sumRegion(int row1, int col1, int row2, int col2) {
        int biggest = rectangleSum[row2][col2];
        int upper = row1==0 ? 0 : rectangleSum[row1-1][col2];
        int leftWithOutUp = col1==0 ? 0 : rectangleSum[row2][col1-1];
        int dup = row1==0 || col1==0 ? 0 : rectangleSum[row1-1][col1-1];

        return biggest -(upper + leftWithOutUp - dup);
    }
}

/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * int param_1 = obj.sumRegion(row1,col1,row2,col2);
 */