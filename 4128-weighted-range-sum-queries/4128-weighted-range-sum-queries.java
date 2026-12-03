class Solution {
    class SegmentTree {
        long[] tree;
        int n;

        SegmentTree(long[] arr) {
            n = arr.length;
            tree = new long[4 * n];
            build(arr, 0, 0, n - 1);
        }

        void build(long[] arr, int node, int l, int r) {
            if (l == r) {
                tree[node] = arr[l];
            } else {
                int mid = (l + r) / 2;
                build(arr, 2 * node + 1, l, mid);
                build(arr, 2 * node + 2, mid + 1, r);
                tree[node] = tree[2 * node + 1] + tree[2 * node + 2];
            }
        }

        long query(int node, int l, int r, int ql, int qr) {
            if (qr < l || ql > r) return 0;
            if (ql <= l && r <= qr) return tree[node];
            int mid = (l + r) / 2;
            long left = query(2 * node + 1, l, mid, ql, qr);
            long right = query(2 * node + 2, mid + 1, r, ql, qr);
            return left + right;
        }

        void update(int node, int l, int r, int idx, long val) {
            if (l == r) {
                tree[node] = val;
            } else {
                int mid = (l + r) / 2;
                if (idx <= mid)
                    update(2 * node + 1, l, mid, idx, val);
                else
                    update(2 * node + 2, mid + 1, r, idx, val);
                tree[node] = tree[2 * node + 1] + tree[2 * node + 2];
            }
        }

        long query(int l, int r) {
            return query(0, 0, n - 1, l, r);
        }

        void update(int idx, long val) {
            update(0, 0, n - 1, idx, val);
        }
    }

    public List<Long> rangeWeightedSum(int[] nums, int[][] queries) {
        long[] a1 = new long[nums.length];
        long[] a2 = new long[nums.length];
        for(int i = 0; i < nums.length; i++){
            a1[i] = nums[i];
            a2[i] = (long)((long)(i+1)*(long)nums[i]);
        }
        SegmentTree st1 = new SegmentTree(a1);
        SegmentTree st2 = new SegmentTree(a2);
        List<Long> ans = new ArrayList<>();
        for(int[] q : queries){
            if(q[0] == 2){
                long v1 = st2.query(q[1] , q[2]);
                long v2 = (long)q[1]*st1.query(q[1] , q[2]);
                ans.add(v1-v2);
            }else{
                st1.update(q[1] , (long)q[2]);
                st2.update(q[1] , (long)(q[1]+1)*(long)q[2]);
            }
        }
        return ans;
    }
}