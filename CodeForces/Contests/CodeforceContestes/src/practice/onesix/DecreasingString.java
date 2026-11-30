/**
 * @author rohithvazhathody
 * @date 28 Nov 2026
 * Project: CodeforceContestes
 * File: DecreasingString.java
 */

package practice.onesix;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.StringTokenizer;

/**
 * 
 */
public class DecreasingString {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		FastReader fastReader = new FastReader();
		PrintWriter out = new PrintWriter(System.out);
		int test = fastReader.nextInt();
		while (test-- > 0) {
			String s = fastReader.next();
			long pos = fastReader.nextLong();
			char posChar = findPosChar(s, pos);
			out.print(posChar);
		}
		out.flush();
		out.close();
	}

	private static char findPosChar(String s, long pos) {
		if (pos == 1) {
			return s.charAt(0);
		}
		Long currentLength = (long) s.length();
		long removal = 0;
		// which block might have this
		while (pos > currentLength) {
			pos -= currentLength;
			currentLength--;
			removal++;
		}
		// now try to build the lexicographical smaller one string and its pos will be the answer;
		StringBuilder stack = new StringBuilder();
		for (int index = 0; index < s.length(); index++) {
			char ch = s.charAt(index);
			while (removal > 0 && stack.length() > 0 && stack.charAt(stack.length() - 1) > ch) {
				removal--;
				stack.deleteCharAt(stack.length() - 1);
			}
			stack.append(ch);
		}
		return stack.charAt((int) pos - 1);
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
