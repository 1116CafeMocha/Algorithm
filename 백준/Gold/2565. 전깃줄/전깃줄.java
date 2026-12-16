import java.io.*;
import java.util.Arrays;
import java.util.StringTokenizer;

// 두 전봇대 A, B에서 한 쪽을 기준으로 정렬. (A 기준으로 하자)
// 나머지 전봇대의 전깃줄 위치 확인, 거기서 최장 증가 부분 수열(LIS) 구하기
// 전체 줄 개수 N - LIS

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader((System.in)));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st;

        int N = Integer.parseInt(br.readLine());
        int[][] lines = new int[N][2];

        for(int i=0; i<N; i++){
            st = new StringTokenizer(br.readLine());
            lines[i][0] = Integer.parseInt(st.nextToken());
            lines[i][1] = Integer.parseInt(st.nextToken());
        }

        Arrays.sort(lines, (a, b) -> Integer.compare(a[0], b[0]));

        // LIS
        int[] dp = new int[N];

        Arrays.fill(dp, 1);

        int max = 1;

        for(int i=0; i<N; i++){
            for(int j=0; j<i; j++){

                if(lines[j][1] < lines[i][1])
                    dp[i] = Math.max(dp[i], dp[j] + 1);
            }
            max = Math.max(max, dp[i]);
        }
        bw.write(Integer.toString(N - max));

        bw.flush();
    }

}
