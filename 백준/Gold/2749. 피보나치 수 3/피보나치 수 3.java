import java.io.*;

// pre post 변수 두고 for문으로 돌리면 O(N)으로 시간 초과남
// '피사노 주기' 이용해서 아예 계산 횟수 자체를 줄이는 문제였다...
// 피사노 주기 : 피보나치 수열의 각 항을 특정 수로 나눈 나머지는 일정 주기로 반복된다.
// 주기의 성질 : 나누는 수가 10^k이고 k>=2라면 주기는 15*10^(k-1)
// 문제에서 나누는 수가 1_000_000이니까 피사노 주기는 1_500_000

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader((System.in)));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        // 피사노 주기로 % 해줌
        long N = Long.parseLong(br.readLine()) % 1_500_000;

        if(N<=1){
            bw.write(Long.toString(N));
            bw.flush();
            return;
        }

        int pre = 0;
        int post = 1;
        int now = 0;

        for(long i=2; i<=N; i++){
            now = (pre + post) % 1_000_000;
            pre = post;
            post = now;
        }

        bw.write(Integer.toString(now));

        bw.flush();
    }

}
