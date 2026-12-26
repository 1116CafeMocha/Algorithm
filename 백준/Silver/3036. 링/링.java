import java.io.*;
import java.util.StringTokenizer;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader((System.in)));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int N = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());

        int R1 =  Integer.parseInt(st.nextToken());

        for(int i=1; i<N; i++){
            int r = Integer.parseInt(st.nextToken());
            int g = gcd(R1, r);

            bw.write(R1/g+"/"+r/g+"\n");
        }

        bw.flush();
    }

    public static int gcd(int a, int b){
        while(b != 0){
            int temp = a%b;
            a = b;
            b = temp;
        }
        return a;
    }

}
