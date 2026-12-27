import java.io.*;
import java.util.StringTokenizer;

// 실제 값을 만들고 수행했더니 출력 초과도 나고 문제가 있었음.
// 자릿수의 최대공약수 구하고 그만큼 1 붙여주기로 해결!

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader((System.in)));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st = new StringTokenizer(br.readLine());

        long a = Long.parseLong(st.nextToken());
        long b = Long.parseLong(st.nextToken());

        for(long i=0L; i<gcd(a, b); i++){
            bw.write("1");
        }

        bw.flush();
    }

    public static long gcd(long a, long b){
        while(b != 0){
            long temp = a%b;
            a = b;
            b = temp;
        }
        return a;
    }

}
