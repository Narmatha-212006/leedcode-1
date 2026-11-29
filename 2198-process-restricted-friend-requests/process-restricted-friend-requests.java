class Solution {
    private static class UnionFind {
        private final int[] parent;
        private final int[] rank;

        UnionFind(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        void union(int a, int b) {
            int rootA = find(a);
            int rootB = find(b);
            if (rootA == rootB) {
                return;
            }
            if (rank[rootA] < rank[rootB]) {
                parent[rootA] = rootB;
            } else if (rank[rootA] > rank[rootB]) {
                parent[rootB] = rootA;
            } else {
                parent[rootB] = rootA;
                rank[rootA]++;
            }
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        UnionFind uf = new UnionFind(n);
        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];
            int ru = uf.find(u);
            int rv = uf.find(v);

            boolean canMerge = true;
            if (ru != rv) {
                for (int[] res : restrictions) {
                    int rx = uf.find(res[0]);
                    int ry = uf.find(res[1]);

                    if ((rx == ru && ry == rv) || (rx == rv && ry == ru)) {
                        canMerge = false;
                        break;
                    }
                }
            }

            if (canMerge) {
                if (ru != rv) {
                    uf.union(ru, rv);
                }
                ans[i] = true;
            } else {
                ans[i] = false;
            }
        }

        return ans;
    }
}