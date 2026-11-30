import java.util.ArrayList;
import java.util.List;

public class DFS {
    public static List<Integer> DM_DFS(int[][] graph, int start) {
        return dfs(graph, start);
    }

    // 깊이 우선 탐색: start 정점에서 시작해 방문한 순서를 리스트로 반환
    // graph는 1번 정점부터 쓰는 인접 행렬 (크기 n + 1, 0번 인덱스는 사용 안 함)
    public static List<Integer> dfs(int[][] graph, int start) {
        int n = graph.length - 1;
        boolean[] visited = new boolean[n + 1];
        List<Integer> result = new ArrayList<>();

        visit(graph, start, visited, result);

        return result;
    }

    // 현재 정점을 방문하고, 방문하지 않은 인접 정점을 번호가 작은 것부터 재귀로 따라감
    private static void visit(int[][] graph, int current, boolean[] visited, List<Integer> result) {
        int n = graph.length - 1;
        visited[current] = true;
        result.add(current);

        for (int i = 1; i <= n; i++) {
            if (graph[current][i] != 0 && visited[i] == false) {
                visit(graph, i, visited, result);
            }
        }
    }
}
