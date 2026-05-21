package com.kannanrameshrk;

import java.util.*;

public class NetworkServer {

    static boolean[] visited;

    public static void main(String[] args) {
        int n = 6;
        int[][] arr = {{1,2},{2,3},{4,5},{5,6}};
        int hackedServer = 2;

        int[][] matrix = new int[n+1][n+1];

        // Build adjacency matrix
        for(int i = 0; i < arr.length; i++) {
            int a = arr[i][0];
            int b = arr[i][1];
            matrix[a][b] = 1;
            matrix[b][a] = 1;
        }

        visited = new boolean[n+1];

        // DFS from hacked server
        dfs(hackedServer, matrix, n);

        // Count hacked servers
        int count = 0;
        for (boolean v : visited) {
            if (v) count++;
        }

        System.out.println("Hacked servers count = " + count);

        System.out.println("Servers hacked:");
        for (int i = 1; i <= n; i++) {
            if (visited[i]) System.out.print(i + " ");
        }
    }

    static void dfs(int node, int[][] matrix, int n) {
        visited[node] = true;

        for (int i= 1; i <= n; i++) {
            if (matrix[node][i] == 1 && !visited[i]) {
                dfs(i, matrix, n);
            }
        }
    }
}
