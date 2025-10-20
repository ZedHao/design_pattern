/**
 * 
 */
/**
 * @author zed
 *
 */
package Greedy;

import java.awt.geom.GeneralPath;
import java.util.ArrayList;
import java.util.function.BiConsumer;

import javax.xml.xpath.XPath;

class Greedy{
	public void searchMaxLen(int[] objArr) {
		int i =0;
		int sum=0;
		ArrayList<Integer> arrDesc = new ArrayList<Integer>();
		while (i<objArr.length) {
			if (sum >sum+ objArr[i]) {
				arrDesc.add(sum);
			}
			sum += objArr[i];
			System.out.format("dd%s\n", sum);
			if (sum <0) {
				if (objArr[i] > 0 ){
					sum =objArr[i];
				}else {
					System.out.format("hh%s\n", sum);

					arrDesc.add(sum-objArr[i]);
					sum =0;
				}
			}
			
			i++;
		}
		arrDesc.add(sum);

		System.out.println(arrDesc);
	}
	public void searchMaxLenMain() {
		int[] objArrayList ={-2,1,-3,4,-1,2,1,-5,4};
		this.searchMaxLen(objArrayList);
	}
	
	public static void main(String[] args) {
		Greedy x = new Greedy();
		x.searchMaxLenMain();
	}
}