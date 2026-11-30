/**
 * @author rohithvazhathody
 * @date 30 Nov 2026
 * Project: CodeforceContestes
 * File: RoundDance.java
 */

package practice.onesix;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.StringTokenizer;

/**
 * 
 */
public class RoundDance {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		FastReader fastReader = new FastReader();
		PrintWriter out = new PrintWriter(System.out);
		int test = fastReader.nextInt();
		while (test-- > 0) {
			int n = fastReader.nextInt();
			int[] nums = new int[n + 1];
			for (int index = 1; index <= n; index++) {
				nums[index] = fastReader.nextInt();
			}
			int[] minMax = findMinMax(nums, n);
			out.println(minMax[0] + " " + minMax[1]);
		}
		out.flush();
		out.close();
	}

	private static int[] findMinMax(int[] nums, int n) {
		UnionFind unionFind = new UnionFind(n);
		int closedCycles = 0;
		for (int index = 1; index <= n; index++) {
			int neighbour = nums[index];
			if (index > neighbour && nums[neighbour] == index) {
				continue;
			}
			if (!unionFind.union(index, nums[index])) {
				closedCycles++;
			}

		}
		int maxDance = unionFind.components;
		int openChains = maxDance - closedCycles;
		int minDance = closedCycles + (openChains > 0 ? 1 : 0);
		return new int[] { minDance, maxDance };
	}

	static class UnionFind {
		int n;
		int[] parent;
		int[] rank;
		int components;

		public UnionFind(int n) {
			this.n = n;
			this.components = n;
			this.parent = new int[n + 1];
			this.rank = new int[n + 1];
			for (int index = 0; index <= n; index++) {
				this.parent[index] = index;
			}
		}

		public int find(int p) {
			if (parent[p] != p) {
				return parent[p] = find(parent[p]);
			}
			return parent[p];
		}

		public boolean union(int p, int q) {
			int rootP = find(p);
			int rootQ = find(q);
			if (rootP == rootQ) {
				return false; // cycle detected
			}
			if (rank[rootP] < rank[rootQ]) {
				parent[rootP] = rootQ;
			} else {
				parent[rootQ] = rootP;
				if (rank[rootP] == rank[rootQ]) {
					rank[rootP]++;
				}
			}
			components--;
			return true;
		}

		public int getComponents() {
			return components;
		}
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
