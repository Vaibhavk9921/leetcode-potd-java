package demo;

class Solution {
	public int minimumAverageDifference(int[] nums) {
		int n = nums.length;
		long ans = Integer.MAX_VALUE;
		long leftsum = 0;
		long rightsum = 0;
		int idx = -1;
		// Total Sum
		long sum = 0;
		for (int i = 0; i < n; i++) {
			sum += nums[i];
		}
		for (int i = 0; i < n; i++) {
			leftsum = leftsum + nums[i];
			rightsum = sum - leftsum;
			long n1 = i + 1;
			long n2 = n - n1; // n1+n2=n
			long leftAvg = leftsum / n1;
			long rightAvg = (i == n - 1) ? 0 : rightsum / n2;
			long dif = Math.abs(leftAvg - rightAvg);
			if (ans > dif) {
				ans = dif;
				idx = i;
			}
		}
		return idx;
	}
}