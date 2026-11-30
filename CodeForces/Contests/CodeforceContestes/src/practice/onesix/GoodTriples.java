/**
 * @author rohithvazhathody
 * @date 26 Nov 2026
 * Project: CodeforceContestes
 * File: GoodTriples.java
 */

package practice.onesix;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.StringTokenizer;


/**
 * 
 */
public class GoodTriples {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		FastReader fastReader = new FastReader();
		PrintWriter out = new PrintWriter(System.out);
		int test = fastReader.nextInt();
		while (test-- > 0) {
			long n = fastReader.nextLong();
			long totalCount = findTotal(n);
			out.println(totalCount);
		}
		out.flush();
		out.close();
	}
	
	private static long findTotal(long n) {
		if (n == 0) {
			return 1;
		}
		long ways = 1;
		while (n > 0) {
			long d = n % 10;
			ways *= ((d + 1) * (d + 2)) / 2;
			n /= 10;
		}
		return ways;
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
