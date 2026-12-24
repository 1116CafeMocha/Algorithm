import java.io.*;
import java.math.BigInteger;

// int 범위 넘어가서 배열 인덱스로 에라토스테네스의 체 안됨...
// -> 확률적 소수 판별법을 쓰면 된다고 한다!
// BigInteger 클래스에 있는 isProbablePrime 메서드 쓰면 간단.

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader((System.in)));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int T = Integer.parseInt(br.readLine());

        while(T-- > 0){
            long N = Long.parseLong(br.readLine());

            while(true){
                if(BigInteger.valueOf(N).isProbablePrime(15)){
                    bw.write(N+"\n");
                    break;
                }
                N++;
            }
        }

        bw.flush();
    }

}
