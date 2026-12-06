import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Deque;

public class Main {
	
	static Deque<Integer> deq;
	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		int N = Integer.parseInt(br.readLine());
		
		for(int i=N-1; i>=0; i--) {
			for(int j=0; j<(N-1)-i; j++) bw.write(" ");
			for(int j=0; j<i*2+1; j++) bw.write("*");
			bw.newLine();
		}
		for(int i=1; i<N; i++) {
			for(int j=0; j<(N-1)-i; j++) bw.write(" ");
			for(int j=0; j<i*2+1; j++) bw.write("*");
			bw.newLine();
		}
		
		bw.flush();
		bw.close();
	}

}