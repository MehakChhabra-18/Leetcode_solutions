
class NumArray {

    int[] segmentTree;
    int n;

    public NumArray(int[] nums) {
        n = nums.length;
        segmentTree = new int[4 * n];

        build(nums, 0, 0, n - 1);
    }

    public void build(int[] nums, int currIndex, int start, int end) {

        if (start == end) {
            segmentTree[currIndex] = nums[start];
            return;
        }

        int mid = start + (end - start) / 2;

        build(nums, 2 * currIndex + 1, start, mid);
        build(nums, 2 * currIndex + 2, mid + 1, end);

        segmentTree[currIndex] =
            segmentTree[2 * currIndex + 1] +
            segmentTree[2 * currIndex + 2];
    }

    public void update(int index, int val) {
        updateTree(0, 0, n - 1, index, val);
    }

    public void updateTree(int currIndex, int start, int end,
                           int index, int val) {

        if (start == end) {
            segmentTree[currIndex] = val;
            return;
        }

        int mid = start + (end - start) / 2;

        if (index <= mid) {
            updateTree(2 * currIndex + 1, start, mid, index, val);
        }
        else {
            updateTree(2 * currIndex + 2, mid + 1, end, index, val);
        }

        segmentTree[currIndex] =
            segmentTree[2 * currIndex + 1] +
            segmentTree[2 * currIndex + 2];
    }

    public int sumRange(int left, int right) {
        return query(0, 0, n - 1, left, right);
    }

    public int query(int currIndex, int start, int end,
                     int left, int right) {

        if (left <= start && end <= right) {
            return segmentTree[currIndex];
        }

        if (end < left || start > right) {
            return 0;
        }

        int mid = start + (end - start) / 2;

        int leftSum = query(2 * currIndex + 1,
                            start, mid, left, right);

        int rightSum = query(2 * currIndex + 2,
                             mid + 1, end, left, right);

        return leftSum + rightSum;
    }
}
