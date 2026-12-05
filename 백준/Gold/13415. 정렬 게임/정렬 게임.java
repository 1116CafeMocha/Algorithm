import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.StringTokenizer;

// 나중에 수행하는 정렬의 점위가 이전 정렬보다 크거나 같다면, 그 이전 정렬은 무시해도 된다!

public class Main {
	
	static Deque<Integer> deq;
	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		StringTokenizer st;
		
		// 수열의 개수 N
		int N = Integer.parseInt(br.readLine());
		
		// 수열의 원소 배열 arr
		int[] arr = new int[N];
		
		st = new StringTokenizer(br.readLine());
		for(int i=0; i<N; i++) arr[i] = Integer.parseInt(st.nextToken());
		
		// 세트의 개수 K
		int K = Integer.parseInt(br.readLine());
		
		deq = new ArrayDeque<>();
		
		while(K-- > 0) {
			// 첫 번째 원소부터 A번째 원소까지 오름차순 정렬,
			// 첫 번째 원소부터 B번째 원소까지 내림차순 정렬
			
			st = new StringTokenizer(br.readLine());
			int A = Integer.parseInt(st.nextToken());
			int B = Integer.parseInt(st.nextToken());
			
			addOrder(A);
			addOrder(-B);
		}
		
		// 가장 큰 정렬 범위만큼 오름차순 정렬
		int range = Math.abs(deq.peekFirst());
		Arrays.sort(arr, 0, range);
		
		int[] result = arr.clone();
		
		int left = 0;
		int right = range - 1;
		
		while(!deq.isEmpty()) {
			int order = deq.pollFirst();
			
			int now = Math.abs(order);
			
			int next = deq.isEmpty() ? 0 : Math.abs(deq.peekFirst());
			
			for(int i=now-1; i>= next; i--) {
				if(order > 0) result[i] = arr[right--];
				else result[i] = arr[left++];
			}
		}
		
		for(int n : result) bw.write(n + " ");
		
		bw.flush();
		bw.close();
	}
	
	// deq에 정렬 명렬 추가
	static void addOrder(int order) {
		while(!deq.isEmpty()&&Math.abs(deq.peekLast()) <= Math.abs(order))
			deq.pollLast();
		
		deq.addLast(order);
	}

}