package DoublePoint;

import java.awt.font.TextMeasurer;
import java.util.ArrayList;
import java.util.Arrays;

import javax.naming.ldap.SortControl;
import javax.net.ssl.CertPathTrustManagerParameters;


class DoublePoint {

	/*移除元素
	 * 示例 2: 给定 nums = [0,1,2,2,3,0,4,2], val = 2, 函数应该返回新的长度 5, 
	 * 并且 nums 中的前五个元素为 0, 1, 3, 0, 4 */
	public void RemoveList() {
		int[] xList = {0,1,2,2,3,0,4,2};
		int i = 0;
		int j = 0;
		int searchNum = 2; 
		while(i<xList.length) {
			if(xList[i]==searchNum ) {
				while(j<xList.length&&xList[j]==searchNum) {
					j++;
				} 
				if( j< xList.length) {
					System.out.format("i%s_j%s_%s\n",i, j,xList[j]);
					
					xList[i] = xList[j];
					
				}
			
				
			}else {
				if( j< xList.length) {
					xList[i] = xList[j];
				}
			}
			
			i++;
			j++;
			
		}
		System.out.println(Arrays.toString(xList));
	}
	
	
	public void RemoveList1() {
		int[] xList = {0,1,2,2,3,0,4,2};
		int slowIdx = 0;
		int searchNum = 2; 
		for (int fastIdx = 0; fastIdx < xList.length; fastIdx++) {
			if (xList[fastIdx] != searchNum) {
				xList[slowIdx] = xList[fastIdx];
				slowIdx++;
			}
			
		}
	
		System.out.println(Arrays.toString(xList));
	}

   /*
    * 给你一个包含 n 个整数的数组 nums，判断 nums 中是否存在三个元素 a，b，c ，使得 a + b + c = 0 ？请你找出所有满足条件且不重复的三元组。

	注意： 答案中不可以包含重复的三元组。

	示例：

	给定数组 nums = [-1, 0, 1, 2, -1, -4]，
	TODO
	满足要求的三元组集合为： [ [-1, 0, 1], [-1, -1, 2] ]#
    * */
	public void ThreeNumZero() {
		int[] xList = {-1, 0, 1, 2, -1, -4};
		Arrays.sort(xList);
		System.out.println(Arrays.toString(xList));
		ArrayList<int[]> resultArrayList = new ArrayList<int[]>();
		for (int i = 0; i < xList.length; i++) {
			if (xList[i] > 0) {
				continue;
			}
			int left = i+1;
			int right = xList.length -1;
			while (left<right) {
				if(xList[i]+xList[left]+xList[right] >0) {	
					right--;
				}else if (xList[i]+xList[left]+xList[right] <0) {
					left++;
				}else {
					int[] tmp  = {xList[i],xList[left],xList[right]};
					resultArrayList.add(tmp);
				} 
				left++;
				right--;
			}
		}
		for (int[] is : resultArrayList) {
			System.out.println(Arrays.toString(is));

		}

	}

	public static void main(String[] args) {
		DoublePoint xDoublePoint = new DoublePoint();
		xDoublePoint.RemoveList1();
		xDoublePoint.ThreeNumZero();
	}
}