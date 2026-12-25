import java.io.*;
import java.util.StringTokenizer;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader((System.in)));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st;

        int T = Integer.parseInt(br.readLine());

        while(T-- > 0){
            st = new StringTokenizer(br.readLine());

            int N = Integer.parseInt(st.nextToken());
            int[] arr = new int[N];
            long answer = 0;

            for(int i=0; i<N; i++) arr[i] = Integer.parseInt(st.nextToken());

            for(int i=0; i<N-1; i++){
                for(int j=i+1; j<N; j++){
                    answer += gcd(arr[i], arr[j]);
                }
            }

            bw.write(answer + "\n");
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
