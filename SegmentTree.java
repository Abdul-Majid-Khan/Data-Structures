
class SegmentTree {
    private final int[] tree;
    private final int n;

    SegmentTree(int[] arr) {
        n = arr.length;
        tree = new int[4 * n];
        build(1, 0, n - 1, arr);
    }

    private void build(int node, int start, int end, int[] arr) {
        if (start == end) {
            tree[node] = arr[start];
            return;
        }

        int mid = start + (end - start) / 2;

        build(2 * node, start, mid, arr);
        build(2 * node + 1, mid + 1, end, arr);

        pull(node);
    }

    private void pull(int node) {
        tree[node] = tree[2 * node] + tree[2 * node + 1];
    }

    public int query(int l, int r) {
        return query(1, 0, n - 1, l, r);
    }

    private int query(int node, int start, int end, int l, int r) {
        if (r < start || end < l) {
            return 0;
        }

        if (l <= start && end <= r) {
            return tree[node];
        }

        int mid = start + (end - start) / 2;

        return query(2 * node, start, mid, l, r)
             + query(2 * node + 1, mid + 1, end, l, r);
    }

    public void update(int idx, int value) {
        update(1, 0, n - 1, idx, value);
    }

    private void update(int node, int start, int end,
                        int idx, int value) {
        if (start == end) {
            tree[node] = value;
            return;
        }

        int mid = start + (end - start) / 2;

        if (idx <= mid) {
            update(2 * node, start, mid, idx, value);
        } else {
            update(2 * node + 1, mid + 1, end, idx, value);
        }

        pull(node);
    }
}

class Main {
    public static void main(String[] args) {
        int[] arr = {2, 1, 5, 3};

        SegmentTree st = new SegmentTree(arr);

        System.out.println(st.query(1, 2)); // 6

        st.update(2, 10);

        System.out.println(st.query(1, 2)); // 11
        System.out.println(st.query(0, 3)); // 16
    }
}
