import java.io.*;
import java.util.Arrays;
import java.util.StringTokenizer;

// 이분 탐색

public class Main {
    static int N, C;
    static int[] houses;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader((System.in)));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        C = Integer.parseInt(st.nextToken());

        houses = new int[N];

        for(int i=0; i<N; i++)
            houses[i] = Integer.parseInt(br.readLine());

        Arrays.sort(houses);

        // 이분탐색
        int left = 1;

        int right = houses[N-1] - houses[0];

        int answer = 0;

        while(left <= right){
            int mid = left + (right - left) / 2;

            if(check(mid)){
                answer = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        bw.write(Integer.toString(answer));
        bw.flush();
    }

    // 공유기 설치 가능 여부 확인
    // 공유기 사이 거리가 d 이상이 되도록 해야 함!
    static boolean check(int d){
        // 맨 처음 집 설치하고 시작
        int count = 1;

        // 마지막으로 설치한 집
        int last = houses[0];

        for(int i=1; i<N; i++){
            if(houses[i] - last >= d){
                count++;

                last = houses[i];

                // C 채웠으면 true 리턴
                if(count >= C) return true;
            }
        }

        // C개 설치 실패한 경우 false
        return false;
    }
}
