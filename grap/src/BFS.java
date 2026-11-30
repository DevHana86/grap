public class BFS {
    public static int[] DM_BFS(int[][] graph, int start) {
        return bfs(graph, start);
    }

    public static int[] bfs(int[][] graph, int start) {
        int n = graph.length - 1;
        boolean[] visited = new boolean[n + 1];
        int[] queue = new int[n];

        int front = 0;
        int rear = 1;

        queue[0] = start;
        visited[start] = true;

        while (front < rear) {
            int current = queue[front];
            front++;

            for (int i = 1; i <= n; i++) {
                if (graph[current][i] == 1 && visited[i] == false) {
                    queue[rear] = i;
                    rear++;
                    visited[i] = true;
                }
            }
        }

        int[] result = new int[rear];

        for (int i = 0; i < rear; i++) {
            result[i] = queue[i];
        }

        return result;
    }
}
