class Solution {
    private int[] parent;
    private int[] size;

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        size = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        boolean[] result = new boolean[requests.length];

        for (int j = 0; j < requests.length; j++) {
            int rootU = find(requests[j][0]);
            int rootV = find(requests[j][1]);

            if (rootU == rootV) {
                result[j] = true;
                continue;
            }

            boolean allowed = true;
            for (int[] pair : restrictions) {
                int rx = find(pair[0]);
                int ry = find(pair[1]);

                if ((rx == rootU && ry == rootV) || (rx == rootV && ry == rootU)) {
                    allowed = false;
                    break;
                }
            }

            if (allowed) {
                union(rootU, rootV);
                result[j] = true;
            } else {
                result[j] = false;
            }
        }

        return result;
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    private void union(int a, int b) {
        if (a == b) return;
        if (size[a] < size[b]) {
            int temp = a;
            a = b;
            b = temp;
        }
        parent[b] = a;
        size[a] += size[b];
    }
}