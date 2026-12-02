class NumArray {
    int[] subTree;
    int n;
    public NumArray(int[] nums) {
        n=nums.length;
        subTree=new int[4*nums.length];
        build(nums,0,0,n-1);
    }
    
    public void build(int[] nums,int currIndex,int start,int end)
    {
        if(start==end)
        {
            subTree[currIndex]=nums[start];
            return;
        }

        int mid=(start+end)/2;
        build(nums,currIndex*2+1,start,mid);
        build(nums,currIndex*2+2,mid+1,end);
        subTree[currIndex]=subTree[currIndex*2+1]+subTree[currIndex*2+2];
    }

    public int query(int currIndex,int start,int end,int left,int right)
    {
        if(right<start || left>end)
        {
            return 0;
        }
        if(start>=left && end<=right)
        {
            return subTree[currIndex];
        }
        int mid=(start+end)/2;
        return query(2*currIndex+1,start,mid,left,right)+query(2*currIndex+2,mid+1,end,left,right);
    }
    public int sumRange(int left, int right) {
        return query(0,0,n-1,left,right);
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * int param_1 = obj.sumRange(left,right);
 */