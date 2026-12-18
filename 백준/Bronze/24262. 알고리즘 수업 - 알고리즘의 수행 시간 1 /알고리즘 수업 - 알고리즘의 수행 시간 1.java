import java.io.*;

//MenOfPassion(A[], n) {
//    i = ⌊n / 2⌋;  // n / 2 의 내림이므로 n / 2와 같다.
//    return A[i]; // 결국 1번 실행되고 빅오표기로 하면 O(1)이 된다. 그냥 1, 0 출력하는 문제
//}

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader((System.in)));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int N = Integer.parseInt(br.readLine());

        bw.write("1\n0");

        bw.flush();
    }

}
