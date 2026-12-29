import java.io.*;

public class Main {
    static final int MAX = 1_000_000;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader((System.in)));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        long[] arr = new long[MAX + 1];

        for(int i=1; i<=MAX; i++){
            for(int j=i; j<=MAX; j+=i){
                arr[j]+=i;
            }
        }

        for(int i=1; i<=MAX; i++) arr[i] += arr[i-1];

        int T = Integer.parseInt(br.readLine());
        while(T-- > 0){
            int N = Integer.parseInt(br.readLine());

            bw.write(arr[N]+"\n");
        }

        bw.flush();
    }

}
