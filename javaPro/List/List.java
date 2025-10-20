package List;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

import javax.swing.plaf.basic.BasicInternalFrameTitlePane.IconifyAction;
import javax.xml.transform.Templates;
import javax.xml.xpath.XPath;

class List {

	// 平方和排序
	public void doublePointList() {
		int[] x = { -9, -7, -5, -3, -1, 0, 2, 4, 6, 8 };
		int i = 0;
		int idx = -1;
		int j = x.length - 1;
		int[] result = new int[10];
		while (i <= j) {
			idx++;
			if (x[i] * x[i] > x[j] * x[j]) {
				result[idx] = x[i] * x[i];
				i++;
			} else {
				result[idx] = x[j] * x[j];
				j--;
			}

		}
		System.out.println(Arrays.toString(result));
	}
    
	// 求两数之和 等于 目标数的 可能组合 输入：s = 7, nums = [2,3,1,2,4,3] 输出：2 解释：子数组 [4,3] 是该条件下的长度最小的子数组。

	public void moveWin() {
		int[] x = { -9, 3, -5, 7, -1, 0, 2, 4, 6, 8 };
		int[] x1 = { 2, 3, 1, 2, 4, 3 };
		ArrayList<int[]> trace = new ArrayList<int[]>();
		int goalNum = 7;
		int result = 9999;
		int i = 0;
		int sum = 0;
		for (int j = 0; j < x.length; j++) {
			sum +=x[j];
			while (sum>=goalNum) {
				int subLen = j-i+1;
				if(subLen<result) {
					int[] temp = new int[]{x[i],x[j]};
					trace.add(temp);
					result = subLen;
				}
				sum -=x[i];
				i++;
			}
			
		}
		System.err.println(result);
		for (int[] js : trace) {

			System.err.println(Arrays.toString(js));
			

		}
	}

	public static void main(String[] args) {
		List aList = new List();
		// aList.doublePointList();
		aList.moveWin();
	}

}
