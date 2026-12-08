
class NumMatrix {

    int[][] tree;
    int m, n;

    public NumMatrix(int[][] matrix) {

        m = matrix.length;
        n = matrix[0].length;

        tree = new int[m][4 * n];

        for(int i = 0; i < m; i++) {
            build(matrix[i], i, 0, 0, n - 1);
        }
    }

    public void build(int[] nums, int row,
                      int index, int start, int end) {

        if(start == end) {
            tree[row][index] = nums[start];
            return;
        }

        int mid = (start + end) / 2;

        build(nums, row, 2 * index + 1, start, mid);
        build(nums, row, 2 * index + 2, mid + 1, end);

        tree[row][index] =
            tree[row][2 * index + 1] +
            tree[row][2 * index + 2];
    }

    public int query(int row, int index,
                     int start, int end,
                     int left, int right) {

        if(left <= start && end <= right)
            return tree[row][index];

        if(end < left || start > right)
            return 0;

        int mid = (start + end) / 2;

        int a = query(row, 2 * index + 1,
                      start, mid, left, right);

        int b = query(row, 2 * index + 2,
                      mid + 1, end, left, right);

        return a + b;
    }

    public int sumRegion(int row1, int col1,
                         int row2, int col2) {

        int sum = 0;

        for(int i = row1; i <= row2; i++) {

            sum += query(i, 0, 0, n - 1,
                         col1, col2);
        }

        return sum;
    }
}
