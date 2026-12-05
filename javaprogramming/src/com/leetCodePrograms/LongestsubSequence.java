/*You are given an integer array nums.
Return the length of the longest subsequence in nums whose bitwise XOR is non-zero. If no such subsequence exists, return 0.

Example 1:

Input: nums = [1,2,3]
Output: 2

Explanation:
One longest subsequence is [2, 3]. The bitwise XOR is computed as 2 XOR 3 = 1, which is non-zero.

Example 2:
Input: nums = [2,3,4]
Output: 3

Explanation:
The longest subsequence is [2, 3, 4]. The bitwise XOR is computed as 2 XOR 3 XOR 4 = 5, which is non-zero.

Constraints:
1 <= nums.length <= 105
0 <= nums[i] <= 109 
*/
package com.leetCodePrograms;

import java.util.Scanner;

public class LongestsubSequence {
	public static int subseq(int[] a) {
		int n = a.length;
		int totalXor = 0;
		boolean allzeros = true;
		for (int num : a) {
			totalXor ^= num;
			if (num > 0) {
				allzeros = false;
			}
		}
		if (totalXor > 0) {
			return n;
		}
		return allzeros ? 0 : n - 1;
	}

	@SuppressWarnings("resource")
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int arr[]=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.println("Longest Subsequence: "+subseq(arr));
	}

}
