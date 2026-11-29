import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args)  throws IOException {
        // 인접행렬 만들고 출력
        ShortestPath[] graphs = GrapInput.grap2In();

        System.out.println("2. 최단 경로 구하기 수행 결과\n");

        for (int i = 0; i < graphs.length; i++) {
            ArrayList<ArrayList<Integer>> routes = graphs[i].ShortCut().routes();
            int[] distance = graphs[i].ShortCut().distance();

            System.out.printf("그래프 [%d]\n", i + 1);
            System.out.println("--------------------------");
            System.out.println("시작점: " + 1);

            for (int j = 2; j < routes.toArray().length; j++) {
                System.out.printf("정점 [%d]: ", j);
                for (int k = 0; k < routes.get(j).toArray().length; k++) {
                    if (k == (routes.get(j).toArray().length - 1)) {
                        System.out.print(routes.get(j).get(k) + ", ");
                    }
                    else {
                        System.out.print(routes.get(j).get(k) + " - ");
                    }
                }
                System.out.println("길이: " + distance[j]);
            }

            System.out.println("============================\n");
        }
    }
}