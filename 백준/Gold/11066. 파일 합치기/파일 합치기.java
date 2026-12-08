import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class Main {
	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		StringTokenizer st;
		
		int T = Integer.parseInt(br.readLine());
		while(T-- > 0) {
			// 파일의 개수 K
			int K = Integer.parseInt(br.readLine());
			
			// 파일 배열 (누적합)
			int[] files = new int[K+1];
			
			// 최소비용 dp 배열
			int[][] dp = new int[K+1][K+1];
			
			st = new StringTokenizer(br.readLine());
			for(int i=1; i<=K; i++) {
				int file = Integer.parseInt(st.nextToken());
				files[i] = files[i-1] + file;
			}
			
			for(int i=2; i<=K; i++) {
				
				for(int start=1; start<=K-i+1; start++) {
					int end = start + i - 1;
					
					int sum = files[end] - files[start - 1];
					
					dp[start][end] = Integer.MAX_VALUE;
					
					for(int mid = start; mid<end; mid++) {
						int left = dp[start][mid];
						
						int right = dp[mid+1][end];
						
						int cost = left + right + sum;
						
						dp[start][end] = Math.min(dp[start][end], cost);
					}
				}
			}
			
			bw.write(dp[1][K]+"\n");
		}
		
		bw.flush();
		bw.close();
	}

}