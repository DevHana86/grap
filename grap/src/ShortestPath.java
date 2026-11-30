import java.lang.reflect.Array;
import java.util.ArrayList;

public class ShortestPath {

    int n; // 정점 수 저장
    int[][] grap;
    long[] distance;

    ArrayList<ArrayList<Integer>> routes = new ArrayList<>();

    ShortestPath(int n) {
        this.n = n;

        // 0 점점은 없기 때문에 이렇게 배열 만듦
        this.grap = new int[n + 1][n + 1];
        this.distance = new long[n + 1];

        for (int i = 2; i < n + 1; i++) {
            this.distance[i] = -1;
        }

        for (int i = 0; i < n + 1; i++) {
            ArrayList<Integer> route = new ArrayList<>();
            routes.add(route);
        }
        routes.get(1).add(1);
    }

    public record Result(long[] distance, ArrayList<ArrayList<Integer>> routes) {}


    public Result DM_SP() {
        return ShortCut();
    }

    public Result ShortCut() {
        // 정점별 최단 경로 기록
        boolean[] visited = new boolean[n + 1];
        for (int i = 1; i < n + 1; i++) {
            // 갈 정점 못 찾은 상태
            int u = -1;

            for (int j = 1; j < n + 1; j++) { // 갈 정점 정하는 반복문
                if (visited[j] || distance[j] == -1) { // 방문했거나 연결되지 않았었으면
                    continue; // 넘어가기
                }

                if (u == -1 || distance[j] < distance[u]) {
                    // 방문 안했는데 연결되어 있고, u가 정해져 있지 않았거나 이번의 u의 거리가 이전 u 후보의 거리보다 작음
                    u = j;
                }
            }
            if (u == -1) { // u가 결국 없으면 종료
                break;
            }
            visited[u] = true;


            // 정한 정점을 토대로 1번부터 각 지점에 대한 경로 계산
            for (int j = 1; j < n + 1; j++) {
                if(this.grap[u][j] == 0) {
                    continue;
                }
                else {
                    if (distance[j] == -1) {
                        distance[j] = grap[u][j]  + distance[u];
                        // u에 있던 경로에 자기자신을 붙인 리스트를 j의 인덱스 경로 이중 리스트에 추가
                        ArrayList<Integer> newRoute = new ArrayList<>(routes.get(u));
                        newRoute.add(j);
                        routes.set(j, newRoute);
                    }
                    else if (distance[j] > (grap[u][j] + distance[u])) { // 새로운 최단 거리 갱신
                        distance[j] = grap[u][j] + distance[u];
                        ArrayList<Integer> newRoute = new ArrayList<>(routes.get(u));
                        newRoute.add(j);
                        routes.set(j, newRoute);

                    }
                }
            }
        }

//        for(int v : distance) {
//            System.out.print(v + " ");
//        }


//        for(int v : routes.get(n)) {
//            System.out.print(v + " ");
//        }
//        System.out.println();
        return new Result(distance, routes);

    }


    public void printGrap() {
        for (int i = 0; i < n + 1; i++) {
            for (int j = 0; j < n + 1; j++) {
                System.out.print(grap[i][j]);
            }
            System.out.println();
        }
    }
}