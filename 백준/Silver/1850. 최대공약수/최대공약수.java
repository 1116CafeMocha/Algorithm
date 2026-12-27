import java.io.*;
import java.util.StringTokenizer;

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
