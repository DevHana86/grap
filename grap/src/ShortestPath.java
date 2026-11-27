public class ShortestPath {

    int n; // 정점 수 저장
    int[][] grap;
    ShortestPath(int n) {
        this.n = n;
        // 0 점점은 없기 때문에 이렇게 배열 만듦
        this.grap = new int[n + 1][n + 1];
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