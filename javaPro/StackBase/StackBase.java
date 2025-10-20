package StackBase;

import java.util.PriorityQueue;
import java.util.Stack;

import javax.net.ssl.CertPathTrustManagerParameters;


public class StackBase{
	
	/*
	 * 有效括号
	 * */
	public void ValidKuohao() {
		String[] x2 = {"(","(",")",")",};
		String[] x3 = {"(",")","(",")",};
		String[] x1 = {"(",")","(",")",")"};

		Stack st = new Stack<>();
		for (int i = 0; i < x1.length; i++) {

			if(x1[i] ==")") {

				if (!st.isEmpty() && st.peek()== "(") {
					st.pop();
				}else {
					st.push(x1[i]);
				}
			}else {
				st.push(x1[i]);
			}
		}
		System.out.println(st.isEmpty());
		System.out.println(st.toString());

	}
	/*
	 * 输入："abbaca"
		输出："ca"
		解释：例如，在 "abbaca" 中，我们可以删除 "bb" 由于两字母相邻且相同，
		这是此时唯一可以执行删除操作的重复项。之后我们得到字符串 "aaca"，
		其中又只有 "aa" 可以执行重复项删除操作，所以最后的字符串为 "ca"。
	 * */
	public void delSameStr() {
		Stack st = new Stack<>();
		String[] xList = {"a","b","b","a","c","a","a","c"};

		for (int i = 0; i < xList.length; i++) {
			if(!st.isEmpty() && st.peek()==xList[i]) {
				st.pop();
			}else {
				st.push(xList[i]);
			}
		}
		System.out.println(st.isEmpty());
		System.out.println(st.toString());

	}
	/**
	 * 输入: ["2", "1", "+", "3", " * "]
		输出: 9
		解释: 该算式转化为常见的中缀算术表达式为：((2 + 1) * 3) = 9
		示例 2：
		输入: ["10", "6", "9", "3", "+", "-11", "*", "/", "*", "17", "+", "5", "+"]
		输出: 22
	 * */
	public void PoloExpression() {
		String[] xLiString = {"10", "6", "9", "3", "+", "-11", "*", "/", "*", "17", "+", "5", "+"};
		Stack st = new Stack<>();
		for (int i = 0; i < xLiString.length; i++) {
			try {
				int xInt = Integer.parseInt(xLiString[i]);
				st.push(xInt);
			} catch (Exception e) {
				String x1  = st.pop().toString();
				String x2  = st.pop().toString();
				String x3 = new String();
				switch (xLiString[i]){
				case "+": 
					String tmpString =Integer.toString(Integer.parseInt(x1)+Integer.parseInt(x2));
					st.push(tmpString);
					break;
				
				case "-": 
					String tmpString1 =Integer.toString(Integer.parseInt(x1)-Integer.parseInt(x2));
					st.push(tmpString1);
					break;
				
				case "*": 
					String tmpString2 =Integer.toString(Integer.parseInt(x1)*Integer.parseInt(x2));
					st.push(tmpString2);
					break;
				case "/": 
					String tmpString3 =Integer.toString(Integer.parseInt(x2)/Integer.parseInt(x1));
					st.push(tmpString3);
					break;
				default:
					throw new IllegalArgumentException("Unexpected value: " + xLiString[i]);
				}
			}
		}
		System.out.println(st.isEmpty());
		System.out.println(st.toString());
	}
	/*
	 *给定一个数组 nums，有一个大小为 k 的滑动窗口从数组的最左侧移动到数组的最右侧。
	 *你只可以看到在滑动窗口内的 k 个数字。滑动窗口每次只向右移动一位。
	 *返回滑动窗口中的最大值。 
	 *[1,3,-1,-3,5,3,6,7] k =3
	 * TODO
	 * */
	public void MoveWindowMaxV() {
		
	}
	
	/*
	 * 找topK数据 TODO
	 * */
	public void Topk() {
        PriorityQueue<int[]> pq = new PriorityQueue<>( (pair1, pair2)->pair2[1]-pair1[1] );

	}
	public static void main(String[] args) {
		StackBase test = new StackBase();
		test.ValidKuohao();
		test.delSameStr();
		test.PoloExpression();
		
	}
}