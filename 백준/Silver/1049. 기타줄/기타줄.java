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
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		int M = Integer.parseInt(st.nextToken());
		
		int minPPrice = Integer.MAX_VALUE;
		int minIPrice = Integer.MAX_VALUE;
		
		for(int i=0; i<M; i++) {
			st = new StringTokenizer(br.readLine());
			minPPrice = Math.min(minPPrice, Integer.parseInt(st.nextToken()));
			minIPrice = Math.min(minIPrice, Integer.parseInt(st.nextToken()));
		}
		
		int cost = 0;
		
		if(minPPrice >= minIPrice * 6) {
			cost = N*minIPrice;
		} else {
			cost += N/6*minPPrice;
			cost += Math.min(N%6*minIPrice, minPPrice);
		}
		
		bw.write(Integer.toString(cost));
		
		bw.flush();
		bw.close();
	}


}