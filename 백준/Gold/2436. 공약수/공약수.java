import java.io.*;
import java.util.StringTokenizer;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader((System.in)));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st = new StringTokenizer(br.readLine());

        long G = Long.parseLong(st.nextToken());
        long L = Long.parseLong(st.nextToken());

        long M = L / G;
        long a = 1;
        long b = M;

        for(long i=(long)Math.sqrt(M); i>= 1; i--){
            if(M%i == 0){
                long tempA = i;
                long tempB = M/i;

                if(gcd(tempA, tempB) == 1){
                    a = tempA;
                    b = tempB;
                    break;
                }
            }
        }

        bw.write(G*a + " " + G*b);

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
