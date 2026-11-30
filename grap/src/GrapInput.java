import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import java.util.ArrayList;
import java.util.List;

public class GrapInput {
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
                int n = Integer.parseInt(vCount);
                ShortestPath sp = new ShortestPath(n);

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
                            sp.grap[mainV][currentV] = currentW;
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
