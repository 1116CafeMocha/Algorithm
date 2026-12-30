import java.io.*;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.StringTokenizer;

// L 만큼 빼서 정렬하면 시간 초과
// 슬라이딩 윈도우와 덱으로 해결
// 매번 최솟값 찾는게 아니라 이전에 확인한 것 중 앞으로 최솟갚이 될 가능성이 있는 것만 유지

public class Main {

    static class Node {
        int idx;
        int val;

        Node(int idx, int val) {
            this.idx = idx;
            this.val = val;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader((System.in)));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int L = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        Deque<Node> dq = new ArrayDeque<>();

        for(int i=0; i<N; i++) {
            int now = Integer.parseInt(st.nextToken());

            // 범위 나간거 제거
            while(!dq.isEmpty() && dq.peekFirst().idx <= i-L)
                dq.pollFirst();

            // now보다 큰거 제거
            while(!dq.isEmpty() && dq.peekLast().val >= now)
                dq.pollLast();

            // now 추가
            dq.offerLast(new Node(i, now));

            bw.write(dq.peekFirst().val + " ");

        }

        bw.flush();
    }

}
