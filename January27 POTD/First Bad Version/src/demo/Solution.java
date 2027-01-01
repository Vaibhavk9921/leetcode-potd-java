package demo;
/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

class VersionControl {
	boolean isBadVersion(int version) {
		int bad = 0;
		if (bad == version) {
			return true;
		}
		return false;
	}
}

public class Solution extends VersionControl {
	public int firstBadVersion(int n) {
		int start = 0;
		int end = n;
		while (start < end) {
			int mid = start + (end - start) / 2;
			if (isBadVersion(mid)) {
				end = mid;
			} else {
				start = mid + 1;
			}
		}
		return end;
	}
}