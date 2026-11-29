import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.StringTokenizer;

// 트리 개수 세기
// 트리 : 사이클이 없는 연결 요소
// 정점이 n개, 간선이 n-1개
// 임의의 두 정점에 대해서 경로가 유일
// -> 순회하다가 처음 만나는 정점 만나면 트리인지 확인.
// BFS ?

public class Main {
	
	static List<Integer>[] graph;
	static boolean[] visited;

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		int testCase = 1;
		
		while(true) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			int N = Integer.parseInt(st.nextToken());
			int M = Integer.parseInt(st.nextToken());
			
			// 입력 끝
			if(N==0 && M==0) break;
			
			// 그래프, 간선정보 입력
			graph = new ArrayList[N+1];
			visited = new boolean[N+1];
			
			for(int i=0; i<=N; i++) graph[i] = new ArrayList<>();
			for(int i=0; i<M; i++) {
				st = new StringTokenizer(br.readLine());
				int n1 = Integer.parseInt(st.nextToken());
				int n2 = Integer.parseInt(st.nextToken());
				graph[n1].add(n2);
				graph[n2].add(n1);
			}
			
			int count = 0;
			
			for(int i=1; i<=N; i++) {
				if(visited[i]) continue;
				if(!bfs(i)) continue;
				
				count++;
			}
			
			bw.write("Case "+ testCase++ +": ");
			if(count > 1) bw.write("A forest of " + count + " trees.");
			else if(count == 1) bw.write("There is one tree.");
			else bw.write("No trees.");
			
			bw.newLine();
		}
		
		bw.flush();
		bw.close();
	}
	
	static boolean bfs(int start) {
		Queue<Integer> que = new ArrayDeque<>();
		
		que.offer(start);
		visited[start] = true;
		
		int nCnt = 0;
		int eCnt = 0;
		
		while(!que.isEmpty()) {
			int now = que.poll();
			
			nCnt++;
			eCnt += graph[now].size();
			
			for(int next : graph[now]) {
				if(!visited[next]) {
					visited[next] = true;
					que.offer(next);
				}
			}
		}
		
		// 트리 여부 리턴
		return eCnt / 2 == nCnt - 1;
	}

}