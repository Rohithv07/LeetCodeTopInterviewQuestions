/**
 * @author rohithvazhathody
 * @date 29 Nov 2026
 * Project: CodeforceContestes
 * File: ToBecomeMax.java
 */

package practice.onesix;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.StringTokenizer;

/**
 * 
 */
public class ToBecomeMax {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		FastReader fastReader = new FastReader();
		PrintWriter out = new PrintWriter(System.out);
		int test = fastReader.nextInt();
		while (test-- > 0) {
			int n = fastReader.nextInt();
			long k = fastReader.nextLong();
			long[] nums = new long[n];
			for (int index = 0; index < n; index++) {
				nums[index] = fastReader.nextLong();
			}
			long maxVal = findMaxVal(nums, k);
			out.println(maxVal);
		}
		out.flush();
		out.close();
	}

	private static long findMaxVal(long[] nums, long k) {
		long maxVal = 0;
		for (long num : nums) {
			maxVal = Math.max(maxVal, num);
		}
		long low = maxVal;
		long high = maxVal + k;
		long ans = maxVal;
		while (low <= high) {
			long middle = low + (high - low) / 2;
			if (canAchieve(nums, k, middle)) {
				ans = middle;
				low = middle + 1;
			} else {
				high = middle - 1;
			}
		}
		return ans;
	}

	private static boolean canAchieve(long[] nums, long k, long middle) {
		int length = nums.length;
		for (int index = 0; index < length; index++) {
			long cost = 0;
			long needed = middle;
			boolean possible = false;
			for (int j = index; j < length; j++) {
				if (nums[j] >= needed) {
					possible = true;
					break;
				}
				if (j == length - 1) {
					possible = false;
					break;
				}
				cost += (needed - nums[j]);
				if (cost > k) {
					break;
				}
				needed--;
			}
			if (possible && cost <= k) {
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
