/**
 * @author rohithvazhathody
 * @date 30 Nov 2026
 * Project: CodeforceContestes
 * File: TrackingSegments.java
 */

package practice.onesix;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.StringTokenizer;

/**
 * 
 */
public class TrackingSegments {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		FastReader fastReader = new FastReader();
		PrintWriter out = new PrintWriter(System.out);
		int test = fastReader.nextInt();
		while (test-- > 0) {
			int n = fastReader.nextInt();
			int m = fastReader.nextInt();
			int[][] segments = new int[m][2];
			for (int index = 0; index < m; index++) {
				segments[index][0] = fastReader.nextInt();
				segments[index][1] = fastReader.nextInt();
			}
			int q = fastReader.nextInt();
			int[] queries = new int[q];
			for (int index = 0; index < q; index++) {
				queries[index] = fastReader.nextInt();
			}
			int minFlip = findMinFlip(segments, n, queries);
			out.println(minFlip);
		}
		out.flush();
		out.close();
	}

	private static int findMinFlip(int[][] segments, int n, int[] queries) {
		int low = 0;
		int high = queries.length - 1;
		int ans = -1;
		while (low <= high) {
			int middle = low + (high - low) / 2;
			if (isPossibleToFlio(segments, n, middle, queries)) {
				ans = middle + 1;
				high = middle - 1;
			} else {
				low = middle + 1;
			}
		}
		return ans;
	}

	private static boolean isPossibleToFlio(int[][] segments, int n, int indexChange, int [] queries) {
		int[] nums = new int[n];
		for (int index = 0; index <= indexChange; index++) {
			nums[queries[index] - 1] = 1;
		}
		int[] prefixSum = new int[n];
		prefixSum[0] = nums[0];
		for (int index = 1; index < n; index++) {
			prefixSum[index] = prefixSum[index - 1] + nums[index];
		}
		for (int[] segment : segments) {
			int l = segment[0] - 1;
			int r = segment[1] - 1;
			int segmentLength = r - l + 1;
			int numberOfOnes = l == 0 ? prefixSum[r] : prefixSum[r] - prefixSum[l - 1];
			if (numberOfOnes > segmentLength - numberOfOnes) {
				return true;
			}
		}
		return false;
	}

	static class FastReader {
		BufferedReader br;
		StringTokenizer st;

		public FastReader() {
			br = new BufferedReader(new InputStreamReader(System.in));
		}

		String next() {
			while (st == null || !st.hasMoreElements()) {
				try {
					st = new StringTokenizer(br.readLine());
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			return st.nextToken();
		}

		int nextInt() {
			return Integer.parseInt(next());
		}

		long nextLong() {
			return Long.parseLong(next());
		}
	}

}
