class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length + 1;
        int[] arr = new int[n + 1];

        for (int i = 0; i < edges.length; i++) {
            arr[edges[i][0]]++;
            arr[edges[i][1]]++;

            if (arr[edges[i][0]] > 1) {
                return edges[i][0];
            }

            if (arr[edges[i][1]] > 1) {
                return edges[i][1];
            }
        }

        return -1;

    }
}