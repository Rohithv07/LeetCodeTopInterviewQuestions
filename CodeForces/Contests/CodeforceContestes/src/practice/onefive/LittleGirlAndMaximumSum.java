/**
 * @author rohithvazhathody
 * @date 25 Nov 2026
 * Project: CodeforceContestes
 * File: LittleGirlAndMaximumSum.java
 */

package practice.onefive;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.StringTokenizer;

/**
 * 
 */
public class LittleGirlAndMaximumSum {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		FastReader fastReader = new FastReader();
		PrintWriter out = new PrintWriter(System.out);
		int test = 1;
		while (test-- > 0) {
			int n = fastReader.nextInt();
			int q = fastReader.nextInt();
			int[] nums = new int[n];
			for (int index = 0; index < n; index++) {
				nums[index] = fastReader.nextInt();
			}
			int[][] queries = new int[q][2];
			for (int index = 0; index < q; index++) {
				queries[index][0] = fastReader.nextInt();
				queries[index][1] = fastReader.nextInt();
			}
			long maxSum = findMaxSum(nums, queries);
			out.println(maxSum);
		}
		out.flush();
		out.close();
	}

	private static long findMaxSum(int[] nums, int[][] queries) {
		int length = nums.length;
		long[] diff = new long[length + 2];
		for (int[] query : queries) {
			diff[query[0]] += 1;
			diff[query[1] + 1] -= 1;
		}
		long[] freq = new long[length + 1];
		for (int index = 1; index <= length; index++) {
			freq[index] = freq[index - 1] + diff[index];
		}
		Arrays.sort(nums);
		Arrays.sort(freq);
		long sum = 0;
		for (int index = 1; index <= length; index++) {
			sum += (freq[index] * nums[index - 1]);
		}
		return sum;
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
