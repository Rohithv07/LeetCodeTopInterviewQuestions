/**
 * @author rohithvazhathody
 * @date 24 Nov 2026
 * Project: CodeforceContestes
 * File: TwoTV.java
 */

package practice.onefive;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

/**
 * 
 */
public class TwoTV {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		FastReader fastReader = new FastReader();
		PrintWriter out = new PrintWriter(System.out);
		int test = 1;
		while (test-- > 0) {
			int n = fastReader.nextInt();
			int[][] interval = new int[n][2];
			for (int index = 0; index < n; index++) {
				interval[index][0] = fastReader.nextInt();
				interval[index][1] = fastReader.nextInt();
			}
			String possible = findIfPossible(interval);
			out.println(possible);
		}
		out.flush();
		out.close();
	}

	private static String findIfPossible(int[][] interval) {
		Arrays.sort(interval, (i1, i2) -> {
			if (i1[0] == i2[0]) {
				return Integer.compare(i1[1], i2[1]);
			}
			return Integer.compare(i1[0], i2[0]);
		});
		Queue<int[]> tv1 = new LinkedList<>();
		Queue<int[]> tv2 = new LinkedList<>();
		for (int[] inter : interval) {
			if (tv1.isEmpty()) {
				tv1.offer(inter);
			} else if (tv2.isEmpty()) {
				tv2.offer(inter);
			} else {
				int[] currentTv1 = tv1.peek();
				int[] currentTv2 = tv2.peek();
				if (currentTv1[1] >= inter[0] && currentTv2[1] >= inter[0]) {
					return "NO";
				}
				if (currentTv1[1] < inter[0]) {
					tv1.poll();
					tv1.offer(inter);
				} else if (currentTv2[1] < inter[0]) {
					tv2.poll();
					tv2.offer(inter);
				}
			}
		}
		return "YES";
	}

	static class FastReader {
		BufferedReader br;
		StringTokenizer st;

		public FastReader() {
			br = new BufferedReader(new InputStreamReader(System.in));
		}

		public String next() {
			try {
				while (st == null || !st.hasMoreTokens()) {
					st = new StringTokenizer(br.readLine());
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
			return st.nextToken();
		}

		public int nextInt() {
			return Integer.parseInt(next());
		}

		public long nextLong() {
			return Long.parseLong(next());
		}
	}

}
