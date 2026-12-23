import java.io.*;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

public class Main {
    static int[] dr = {0, 1, 0, -1};
    static int[] dc = {1, 0, -1, 0};
    static char[][] arr;
    static Set<String> set;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader((System.in)));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st;

        arr = new char[5][5];

        for(int r=0; r<5; r++){
            st = new StringTokenizer(br.readLine());

            for(int c=0; c<5; c++){
                arr[r][c] = st.nextToken().charAt(0);
            }
        }

        set = new HashSet<>();

        for(int r=0; r<5; r++){
            for(int c=0; c<5; c++){
                StringBuilder sb = new StringBuilder();
                sb.append(arr[r][c]);
                mk(r, c, sb);
            }
        }

        bw.write(Integer.toString(set.size()));

        bw.flush();
    }

    public static void mk(int R, int C, StringBuilder sb){

        if(sb.length() == 6){
            set.add(sb.toString());
            return;
        }

        for(int i=0; i<4; i++){
            int nextR = R + dr[i];
            int nextC = C + dc[i];

            if(nextR < 0) continue;
            if(nextC < 0) continue;
            if(nextR >= 5) continue;
            if(nextC >= 5) continue;

            sb.append(arr[nextR][nextC]);
            mk(nextR, nextC, sb);
            sb.deleteCharAt(sb.length()-1);
        }
        return;
    }

}
