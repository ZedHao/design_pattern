package StrDemo;

import java.util.*;
import java.util.concurrent.ArrayBlockingQueue;

import javax.net.ssl.CertPathTrustManagerParameters;
class StrDemo{
	// 反转字符串 输入：["h","e","l","l","o"]
	// 输出：["o","l","l","e","h"]
	public void reverseStr() {
		String[] oldString = {"h","e","l","l","o"};
		int i=0;
		int j=oldString.length-1;
		while (i<j) {
			String tmpStr = oldString[i];
			oldString[i] =oldString[j];
			oldString[j] = tmpStr;
			i++;
			j--;	
		}
		System.out.println(Arrays.toString(oldString));
	} 
	// 入参 str1 str2  求和输出string 
	public String SumString() {
		String n = "12345";
		String m = "12355";
		char [] nChar = new char [n.length()];
		char [] mChar = new char [m.length()];
		for (int i = 0; i < n.length(); i++) {
			nChar[i] = (char) n.indexOf(i);
		}
		for (int j = 0; j < m.length(); j++) {
			mChar[j] = (char) m.indexOf(j);
		}
		int iIdx  = nChar.length-1;
		int jIdx  = mChar.length-1;
		int [] sum = new int[2];
		ArrayList<Integer> result = new ArrayList<Integer>();
		while (iIdx >= 0 || jIdx >= 0) {
			// weishu 
			sum= AddNum(n.charAt(iIdx)-'0', m.charAt(jIdx)-'0',sum[0],  result);
			iIdx --;
			jIdx --;
		}
		String retString  = "";
		for (int i = result.size()-1; i >=0; i--) {
			retString =retString +result.get(i);
		}
		System.out.println(retString);
		return retString;
	}

	// 入参 str1 str2  求和输出string 
	public int[] AddNum(int x, int y, int Jiwei, ArrayList<Integer> result) {
		int[] sum = new int[2]; 
	

		if(x + y + Jiwei> 9) {
			sum[0] = Math.floorDiv(x + y + Jiwei, 10);
			sum[1] =(x + y + Jiwei)%10;
		}else {
			sum[0] = 0;
			sum[1] =(x + y + Jiwei);
		} 
		result.add(sum[1]);
		
		return  sum;
	}
	
	
	/**输入: s = "abcdefg", k = 2 输出: "bacdfeg" 每k个字符串反转 **/
	public void reverseStr1()  {
		String oldStr = "abcdefg";
		String newStr = "";
		int k =2;
		int idx = 0;
		for (int i = 0; i < oldStr.length(); i=i+k) {

			if(i+k<oldStr.length()) {
				if (idx %2 == 0) {
					String tmpStr = new StringBuffer(oldStr.subSequence(i, i+k)).reverse().toString();
					newStr = newStr.concat(tmpStr);
				}else {
					newStr=newStr.concat(oldStr.subSequence(i, i+k).toString());
				}		
			}
			idx++;
		}
		newStr=newStr.concat(oldStr.subSequence(newStr.length(), oldStr.length()).toString());

		System.out.println(newStr);

	}
	/*
	 * 	请实现一个函数，把字符串 s 中的每个空格替换成"%20"。
		示例 1： 输入：s = "We are happy."
		输出："We%20are%20happy."
		*/
	public void replaceSpace() {
		int[] xList = {1,2,0,4,0,6,7,8};// 把0 替换为 1 2 3 
		int[] yList = {5,9,0,4,0,6,7,8,0,0,0,0,0,0};// 把0 替换为 1 2 3 
		int j =yList.length-1;
		int i =yList.length-7;
		while (i>=0) {
			if(yList[i] == 0) {
				yList[j]=1;
				yList[j-1]=2;
				yList[j-2]=3;
				j=j-3;
			}else {
				yList[j] = yList[i];			
				j--;
			}
			i--;
		}
		System.out.println(Arrays.toString(yList));
	}
	
	/*todo
	 * 给定一个字符串，逐个翻转字符串中的每个单词。

		示例 1：
		输入: "the sky is blue"
		输出: "blue is sky the"*/
	public void name() {
		// TODO
	}
	
	/*字符串的左旋转操作是把字符串前面的若干个字符转移到字符串的尾部。
	 * 请定义一个函数实现字符串左旋转操作的功能。比如，输入字符串"abcdefg"和数字2，
	 * 该函数将返回左旋转两位得到的结果"cdefgab"。

		示例 1：
		输入: s = "abcdefg", k = 2
		输出: "cdefgab"
		
		示例 2：
		输入: s = "lrloseumgh", k = 6
		输出: "umghlrlose"*/
	public void name1() {
		// TODO
	}
	/*
	 * 实现 strStr() 函数。
	
	给定一个 haystack 字符串和一个 needle 字符串，在 haystack 字符串中找出 needle 字符串出现的第一个位置 (从0开始)。如果不存在，则返回  -1。
	
	示例 1: 输入: haystack = "hello", needle = "ll" 输出: 2
	
	示例 2: 输入: haystack = "aaaaa", needle = "bba" 输出: -1
	
	说明: 当 needle 是空字符串时，我们应当返回什么值呢？这是一个在面试中很好的问题。 对于本题而言，当 needle 是空字符串时我们应当返回 0 。这与C语言的 strstr() 以及 Java的 indexOf() 定义相符。*/
	
	public void nameKMP3() {
		// TODO
	}
	/**
	 * 给定一个非空的字符串，判断它是否可以由它的一个子串重复多次构成。给定的字符串只含有小写英文字母，并且长度不超过10000。
		
		示例 1:
		输入: "abab"
		输出: True
		解释: 可由子字符串 "ab" 重复两次构成。
		
		示例 2:
		输入: "aba"
		输出: False
	 */
	public void nameKMP4() {
		// TODO
	}
	public static void main(String[] args) {
		StrDemo Test = new StrDemo();
		System.out.println("------颠倒字符串---");
		Test.reverseStr();
		Test.reverseStr1();
		System.out.println("------空格替换%20---");

		Test.replaceSpace();
		System.out.println("------两个string求和---");
		Test.SumString();

	}
}