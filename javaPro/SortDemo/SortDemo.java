package SortDemo;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.spi.LocaleNameProvider;


class SortDemo{
	
	public void swap(int[]xList,int i,int j) {
		int tmp = xList[i];
		xList[i] = xList[j];
		xList[j] = tmp;

	}
	
	
	public void format(int[]xList) {
		int formatN = 2;
		for (int i = 0; i < xList.length; i++) {
		
			System.out.format("-%s-", xList[i]);
			if (i+2 == formatN) {
				System.out.format("\n", "");
				formatN=formatN*2;
			}
		}
		System.out.format("\n", "");

	}
	
	
	// 大顶堆排序 采用数组 父j  左 2i+1 右 2i-1
	public int BigHeapSort(int[] xArr,int i) {
		for (int parentIdx = Math.floorDiv(i,2)-1; parentIdx >=0; parentIdx--) {
			int lIdx = 2*parentIdx+1;
			int rIdx = 2*parentIdx+2;
			if (  lIdx <xArr.length && xArr[lIdx] >xArr[parentIdx]) {
				this.swap(xArr, lIdx, parentIdx);
				/*if (  2*lIdx+1 <xArr.length && (xArr[2*lIdx+1]>xArr[lIdx] || xArr[2*lIdx+2]>xArr[lIdx]) ) {
					BigHeapSort(xArr,xArr.length);
				}*/
			}
			if (rIdx <xArr.length && xArr[rIdx] >xArr[parentIdx]) {
				this.swap(xArr, rIdx, parentIdx);
				/*if (2*rIdx+1 <xArr.length && (xArr[2*rIdx+1]>xArr[rIdx] || xArr[2*rIdx+2]>xArr[rIdx]) ) {
					BigHeapSort(xArr,xArr.length);
				}*/			
				}
		}
		
		return 0;
	}
	public void buildBigHeap(int[] arr, int len) {
    for (int i = Math.floorDiv(len,2) - 1; i >= 0; i--) {
        //根节点小于左子树
        if (2 * i + 1 < len && arr[i] < arr[2 * i + 1]) {
            //交换根节点和左子树的值
            swap(arr, i, 2 * i + 1);
            // $temp = arr[i];
            // arr[i] = arr[2 * i + 1];
            // arr[2 * i + 1] = $temp;
            //检查左子树是否满足大顶堆的性质，如果不满足，则重新调整
            if ((2 * (2 * i + 1) + 1 < len && arr[2 * i + 1] < arr[2 * (2 * i + 1) + 1])
            || (2 * (2 * i + 1) + 2 < len && arr[2 * i + 1] < arr[2 * (2 * i + 1) + 2])) {
                buildBigHeap(arr, len);
            }
        }
        //根节点小于右子树
        if (2 * i + 2 < len && arr[i] < arr[2 * i + 2]) {
            //交换根节点和右子树的值
            swap(arr, i, 2 * i + 2);
            // $temp = arr[i];
            // arr[i] = arr[2 * i + 2];
            // arr[2 * i + 2] = $temp;
            //检查右子树是否满足大顶堆的性质，如果不满足，则重新调整
            if ((2 * (2 * i + 2) + 1 < len && arr[2 * i + 2] < arr[2 * (2 * i + 2) + 1])
            || (2 * (2 * i + 2) + 2 < len && arr[2 * i + 2] < arr[2 * (2 * i + 2) + 2])) {
                buildBigHeap(arr, len);
            }
        }
    }
}
	public void BigHeapSortMain() {
		int[] xArr = { 3, 5, 3, 0, 8, 6, 1, 5, 8, 6, 2, 4, 9, 4, 7, 0, 1, 8, 9, 7, 3, 1, 2, 5, 9, 7, 4, 0, 2, 6 };
		int[] xArrBase = { 3, 5, 3, 0, 8, 6, 1, 5, 8, 6, 2, 4, 9, 4, 7, 0, 1, 8, 9, 7, 3, 1, 2, 5, 9, 7, 4, 0, 2, 6 };
		int[] xArrTest = {10, 20, 15, 25, 50, 30, 40, 35, 45};
		this.BigHeapSort(xArr, xArr.length);
		this.buildBigHeap(xArrBase, xArrBase.length);
		this.BigHeapSort(xArrTest, xArrTest.length);
		
		this.format(xArrTest);

		this.format(xArrBase);
		this.format(xArr);
	}
	

	
	
	public static void main(String[] args) {
		SortDemo xDemo = new SortDemo();
		xDemo.BigHeapSortMain();
	}
}