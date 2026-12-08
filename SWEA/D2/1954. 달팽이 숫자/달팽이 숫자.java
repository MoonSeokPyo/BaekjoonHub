import java.io.*;
import java.util.*;

public class Solution {
	static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
	public static void main(String args[]) throws Exception {
		func_1954();
		
		bw.close();
		br.close();
	}
	
	// 달팽이 숫자
	static void func_1954() throws Exception {
		int[] dy = {0, 1, 0, -1};
		int[] dx = {1, 0, -1, 0};
		StringBuilder sb = new StringBuilder();
		int T = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= T; tc++) {
			int N = Integer.parseInt(br.readLine());
			int[][] arr = new int[N][N];
			int y = 0;
			int x = -1;
			int dir = 0;
			for (int i = 1; i <= N * N; i++) {
				int ny = y + dy[dir];
				int nx = x + dx[dir];
				if (0 <= ny && ny < N && 0 <= nx && nx < N && arr[ny][nx] == 0) {
					arr[ny][nx] = i;
					y = ny;
					x = nx;
				} else {
					dir = (dir + 1) % 4;
					i--;
					continue;
				}
			}
			sb.append('#').append(tc).append('\n');
			for (int i = 0; i < N; i++) {
				for (int j = 0; j < N; j++) {
					sb.append(arr[i][j]).append(' ');
				}
				sb.append('\n');
			}
		}
		bw.write(sb.toString());
	}
}