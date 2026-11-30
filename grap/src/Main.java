import java.io.IOException;
import java.util.List;
import java.util.StringJoiner;

public class Main {
    public static void main(String[] args) throws IOException {
        int[][][] graphs1 = GrapInput.grap1In();
        System.out.println("1. 그래프 탐방 수행 결과\n");

        for (int i = 0; i < graphs1.length; i++) {
            int[][] graph = graphs1[i];
            System.out.printf("그래프 [%d]%n", i + 1);
            System.out.println("----------------------------");
            System.out.println("깊이 우선 탐색");
            System.out.println(formatPath(DFS.DM_DFS(graph, 1)));
            System.out.println("너비 우선 탐색");
            System.out.println(formatPath(BFS.DM_BFS(graph, 1)));
            System.out.println("============================\n");
        }

        ShortestPath[] graphs2 = GrapInput.grap2In();
        System.out.println("2. 최단 경로 구하기 수행 결과\n");

        for (int i = 0; i < graphs2.length; i++) {
            ShortestPath.Result result = graphs2[i].DM_SP();
            System.out.printf("그래프 [%d]%n", i + 1);
            System.out.println("----------------------------");
            System.out.println("시작점: 1");
            for (int j = 2; j < result.distance().length; j++) {
                if (result.distance()[j] == -1) {
                    System.out.printf("정점 [%d]: 경로 없음, 길이: -1%n", j);
                } else {
                    System.out.printf("정점 [%d]: %s, 길이: %d%n", j,
                            formatPath(result.routes().get(j)), result.distance()[j]);
                }
            }
            System.out.println("=========================\n");
        }
    }

    private static String formatPath(List<Integer> path) {
        StringJoiner text = new StringJoiner(" – ");
        for (int v : path) text.add(String.valueOf(v));
        return text.toString();
    }

    private static String formatPath(int[] path) {
        StringJoiner text = new StringJoiner(" – ");
        for (int v : path) text.add(String.valueOf(v));
        return text.toString();
    }
}
