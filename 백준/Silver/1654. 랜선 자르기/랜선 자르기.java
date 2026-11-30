import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;
import java.util.Collections;
import java.util.StringTokenizer;

public class Main {
	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int K = Integer.parseInt(st.nextToken());
		int N = Integer.parseInt(st.nextToken());
		long answer = 0;
		
		Integer[] lan = new Integer[K];
		
		for(int i=0; i<K; i++) 
			lan[i] = Integer.parseInt(br.readLine());
		
		Arrays.sort(lan, Collections.reverseOrder());
		
		long left = 1;
		long right = lan[0];
		
		while(left <= right) {
			long mid = left + (right - left)/2;
			
			long count = 0;
			boolean flag = false;
			
			for(int i=0; i<K; i++) {
				count += lan[i]/mid;
				if(count >= N) {
					flag = true;
					answer = Math.max(answer, mid);
					break;
				}
				if(lan[i]<mid) break;
			}
			
			if(flag) left = mid + 1;
			else right = mid - 1;
		}
		
		bw.write(Long.toString(answer));
		
		bw.flush();
		bw.close();
	}


}