/**
 * 
 */
/**
 * @author zed
 *
 */
package Hmap;

import java.util.HashMap;



class Hmap{
	public boolean judgeHappySum(int num, HashMap<Integer, Integer> result)  {
		int sum=0;
		while (num>0){
            int idx = num%10;
            num = num/10;
            sum += idx*idx;
		}
		if (result.size() >0 &&result.getOrDefault(sum, -1)>0) {
			return false;
		}
		if (sum==1) {
			return true;
		}
		System.out.println(sum);
		System.out.println(result.toString());

		result.put(sum, 1);
		return judgeHappySum(sum,result);
	}
	public void judgeHappySumOut() {
		HashMap<Integer, Integer> result = new HashMap<Integer, Integer>();

		System.out.println(judgeHappySum(18,result));
		
	}
	public static void main(String[] args) {
	Hmap hmap = new Hmap();
	hmap.judgeHappySumOut();
	}
}