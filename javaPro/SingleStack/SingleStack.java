package SingleStack;

import java.awt.image.RescaleOp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Stack;

import javax.xml.xpath.XPath;

class SingleStack{
    /*
     * 		int[] Clist= {73, 74, 75, 71, 69, 72, 76, 73};  还有几天 温度变正
     * */
	public void BetterC(int[] Clist) {
		Stack<Integer> st = new  Stack<Integer>();
		HashMap<Integer,Integer> result = new HashMap<Integer,Integer>();
		for (int i = 0; i < Clist.length; i++) {
			if (st.size()!=0 && Clist[i] > Clist[st.peek()]) {
				while (st.size()!=0 &&Clist[i]>Clist[st.peek()] ) {
					int idx = st.pop();
					System.out.println(idx);
					result.put(idx,i-idx);	
				}
			}
			if (st.size()==0 || Clist[i] < Clist[st.peek()]) {
				st.push(i);
			}
			System.out.println(st.toString());

		}
		
		System.out.println(result);
	}
	public void BetterCMain() {
		int[] Clist= {73, 74, 75, 71, 69, 72, 76, 73};
		this.BetterC(Clist);
	}
	public static void main(String[] args) {
		SingleStack st = new SingleStack();
		st.BetterCMain();
		
	}
	
}