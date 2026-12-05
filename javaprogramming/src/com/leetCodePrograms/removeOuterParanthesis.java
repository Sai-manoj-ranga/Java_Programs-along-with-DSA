package com.leetCodePrograms;

public class removeOuterParanthesis {

	public static void main(String[] args) {
		String s="(()())(()()()((()))";
		String ss=rightOuter(s);
		System.out.println(ss);
	}

	private static String rightOuter(String s) {
		StringBuilder res=new StringBuilder();
		int bal=0;
		for(char ch:s.toCharArray()) {
			if(ch=='(') {
				if(bal>0) {
					res.append(ch);
				}
				bal++;
			}
			else {
				bal--;
				if(bal>0) {
					res.append(ch);
				}
			}
		}
		return res.toString();
	}

}
