package Rebackhuisu;

import java.nio.file.attribute.AclEntry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.spi.LocaleNameProvider;

import javax.xml.xpath.XPath;

class Rebackhuisu {


	
	public Rebackhuisu() {
		System.out.println("------init");

	}
	

	
	public void search(int n,int k, int startIndex, ArrayList<ArrayList<Integer>> result,LinkedList<Integer>   path ) {
		if ( path.size() == k) {
			result.add(new ArrayList<>(path));
			System.out.format("%s,%s,%s\n", result,"---",path);
			return ;
		}
		for (int i = startIndex; i <= n; i++) {
			path.add(i);
			search(n, k, startIndex+1,result,path);
			path.removeLast();
		}
		System.out.format("%s,ccc, %s\n", result,"---");

	}
	public void huisu() {
		Rebackhuisu x = new Rebackhuisu();
		ArrayList<ArrayList<Integer>> resultArrayList = new ArrayList<ArrayList<Integer>>();
		LinkedList<Integer> pathArrayList = new LinkedList<Integer>();
	    x.search(5, 3, 1,resultArrayList,pathArrayList);

		System.out.println("-----");
		System.out.println(resultArrayList);
	}
	public static void main(String[] args) {
			
		
	}
}