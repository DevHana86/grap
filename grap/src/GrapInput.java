import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import java.util.ArrayList;
import java.util.List;

public class GrapInput {
    // input1.txt: 각 줄의 첫 정점과 나머지 인접 정점을 읽는다.
    public static int[][][] grap1In() throws IOException {
        List<int[][]> graphs = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(Path.of("input1.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) continue;
                int n = Integer.parseInt(line.trim());
                int[][] GraphMatrix_1 = new int[n + 1][n + 1];
                for (int i = 0; i < n; i++) {
                    String[] tokens = reader.readLine().trim().split("\\s+");
                    int from = Integer.parseInt(tokens[0]);
                    for (int j = 1; j < tokens.length; j++) {
                        int to = Integer.parseInt(tokens[j]);
                        GraphMatrix_1[from][to] = 1;
                    }
                }
                graphs.add(GraphMatrix_1);
            }
        }
        return graphs.toArray(new int[0][][]);
    }

    // input2.txt 리펙토링
    public static ShortestPath[] grap2In() throws IOException {
        List<ShortestPath> graphs = new ArrayList<>();
        // input2.txt (다익스트라 부분 파일 읽어내기 코드입니다)
        try(BufferedReader reader = Files.newBufferedReader(Path.of("input2.txt"))) {
            // 정점 수 받아내기
            while(true) {
                String vCount = reader.readLine();
                if (vCount ==  null) {
                    break;
                }
                if (vCount.isBlank()) continue;
                int n = Integer.parseInt(vCount.trim());
                ShortestPath sp = new ShortestPath(n);
                int[][] GraphMatrix_2 = sp.grap;

                // 정점 수 만큼 순회하면서 인접행렬 만들기
                for(int i = 0; i < n; i++) {
                    String vString = reader.readLine();
                    String[] vToken = vString.trim().split("\\s+");

                    int mainV = Integer.parseInt(vToken[0]); // 메인 정점
                    int currentV = 0; // 연결된 정점
                    int currentW = 0; // 경로의 가중치

                    // 현재 토큰이 가중치인가?
                    boolean isWeight = false;

                    // 입력 넣기
                    for (int j = 1; j < vToken.length; j++) {
                        if (!isWeight) {
                            currentV = Integer.parseInt(vToken[j]);
                        } else {
                            currentW = Integer.parseInt(vToken[j]);
                            GraphMatrix_2[mainV][currentV] = currentW;
                        }
                        isWeight = !isWeight; // 가중치 인지 여부 역전
                    }
                }
//              sp.printGrap();
                graphs.add(sp);
            }
        }
        return graphs.toArray(new ShortestPath[0]);
    }
}
