public class RangeMonitor {
    int[] tree;
    int n;

    public RangeMonitor(int[] data) {
        n = data.length;
        tree = new int[4 * n];
        build(data, 1, 0, n - 1);
    }

    private void build(int[] data, int node, int start, int end) {
        if (start == end) { tree[node] = data[start]; return; }
        int mid = (start + end) / 2;
        build(data, 2 * node, start, mid);
        build(data, 2 * node + 1, mid + 1, end);
        tree[node] = Math.max(tree[2 * node], tree[2 * node + 1]);
    }

    public void update(int idx, int val, int node, int start, int end) {
        if (start == end) { tree[node] = val; return; }
        int mid = (start + end) / 2;
        if (idx <= mid) update(idx, val, 2 * node, start, mid);
        else update(idx, val, 2 * node + 1, mid + 1, end);
        tree[node] = Math.max(tree[2 * node], tree[2 * node + 1]);
    }

    public int queryMax(int l, int r, int node, int start, int end) {
        if (r < start || end < l) return Integer.MIN_VALUE;
        if (l <= start && end <= r) return tree[node];
        int mid = (start + end) / 2;
        return Math.max(queryMax(l, r, 2 * node, start, mid), queryMax(l, r, 2 * node + 1, mid + 1, end));
    }
}