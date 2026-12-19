import java.io.*;

// 초기 간격들 구해서 최대공약수 찾는 문제
// 유클리드 호제법

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader((System.in)));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int N = Integer.parseInt(br.readLine());

        int[] diff = new int[N-1];

        int start = Integer.parseInt(br.readLine());
        int pre = start;

        for(int i=0; i<N-1; i++){
            int cur = Integer.parseInt(br.readLine());
            diff[i] = Math.abs(cur - pre);
            pre = cur;
        }

        int now = gcd(diff[0], diff[1]);

        for(int i=2; i<N-1; i++){
            now = gcd(now, diff[i]);
        }

        bw.write(Integer.toString((pre - start)/now+1-N));

        bw.flush();
    }

    public static int gcd(int a, int b){
        while(b != 0){
            int temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }

}
