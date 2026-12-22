import java.io.*;

// 1. 문자열 뒤에 'A' 추가
// 2. 문자열을 뒤집고 B를 추가 -> StringBuilder 써서 reverse 해버릴까?

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader((System.in)));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        String S = br.readLine();
        StringBuilder T = new StringBuilder(br.readLine());

        while(T.length() > S.length()){
            int last = T.length() - 1;
            char c = T.charAt(last);

            T.deleteCharAt(last);

            if(c == 'B') T.reverse();
        }

        if(S.contentEquals(T)) bw.write("1");
        else bw.write("0");

        bw.flush();
    }

}
