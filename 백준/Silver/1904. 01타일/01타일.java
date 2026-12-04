import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

// N = N-1에 마지막에 1을 붙이는 경우 + N-1에 마지막에 00을 붙이는 경우 

public class Main {
	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		int N = Integer.parseInt(br.readLine());
		
		if(N == 1) bw.write("1");
		else if(N == 2) bw.write("2");
		else {
			int[] dp = new int[N+1];
			dp[1] = 1;
			dp[2] = 2;
			
			for(int i=3; i<=N; i++)
				dp[i] = (dp[i-2] + dp[i-1]) % 15746;
			
			bw.write(Integer.toString(dp[N]));
		}
		
		bw.flush();
		bw.close();
	}


}