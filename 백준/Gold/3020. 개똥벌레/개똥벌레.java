import java.io.*;
import java.util.StringTokenizer;

// 완전탐색 불가
// 특정 길이 이상의 장애물(석순, 종유석) 개수 구하는 문제.
// 석순, 종유석을 길이별로 카운팅하고 역방향 누적합 구하기 (특정값 이상인거 찾는거니까 역방향)

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader((System.in)));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int H = Integer.parseInt(st.nextToken());

        // 카운팅 배열
        // 석순
        int[] ground = new int[H+1];
        // 종유석
        int[] ceiling = new int[H+1];

        for(int i=0; i<N/2; i++){
            ground[Integer.parseInt(br.readLine())]++;
            ceiling[Integer.parseInt(br.readLine())]++;
        }

        // 역방향 누적합
        for(int i=H-1; i>=1; i--){
            ground[i] += ground[i+1];
            ceiling[i] += ceiling[i+1];
        }

        // 파괴해야 하는 장애물의 최솟값
        int min = Integer.MAX_VALUE;
        // 구간의 수
        int cnt = 0;

        for(int i=1; i<=H; i++){
            int count = ground[i] + ceiling[H-i+1];

            if(count < min){
                min = count;
                cnt = 1;
            }else if (count == min) cnt++;
        }

        bw.write(min + " " + cnt);

        bw.flush();
    }

}
