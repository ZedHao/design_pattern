/**
 * 
 */
/**
 * @author zed
 *
 */
package BTree;

import java.nio.file.NotDirectoryException;
import java.time.Year;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Stack;
import java.util.function.IntPredicate;

import javax.net.ssl.CertPathTrustManagerParameters;
import javax.swing.AbstractSpinnerModel;
import javax.swing.RootPaneContainer;
import javax.swing.text.AbstractDocument.LeafElement;


/***
 * 1. 二叉树深度遍历 前序后续
 * 2. 二叉树广度遍历 层级
 * 3。二叉树求所有路径 递归回溯
 * 4. 二叉树求高度
 * 5. 二叉树求高度差
 * 6. 二叉树左子树之和
 * 7. 二叉树存在路径和=sum
 * */
class BTree {
	public BTree left;
	public BTree right;
	public int V;
	
	public BTree(int v) {
		this.V = v;
	}
	public void addLeft(BTree l) {
		this.left = l;
		
	}
	
	public void addRight(BTree r) {
		this.right = r;
	}
	
	
	public BTree BuildBtreeBFS(int[] xList) {
		BTree BtreeList[]  = new BTree[xList.length];;
		
		for (int i = 0; i < xList.length; i++) {
			BtreeList[i] = new BTree(xList[i]);
		}
		
		for (int i = 0; i < xList.length; i++) {
			if(2*i + 1 <xList.length) {
				BtreeList[i].left = BtreeList[2*i+1];
			}
			if(2*i + 2 <xList.length) {
				BtreeList[i].right = BtreeList[2*i+2];
			}
			
		}
		//     10
		//  21      32
		// 43  54  6   7
		//8 9
		return BtreeList[0];
	}
	
	public BTree BuildBtree() {
		BTree x1 = new BTree(1);
		BTree x2 = new BTree(2);
		BTree x3 = new BTree(3);
		BTree x4 = new BTree(4);
		BTree x5 = new BTree(5);
		BTree x6 = new BTree(6);
		BTree x7 = new BTree(7);
		BTree x8 = new BTree(8);
		x1.addLeft(x2);
		x1.addRight(x3);
		
		x2.addLeft(x4);
		x2.addRight(x5);
		
		x3.addLeft(x6);
		x4.addLeft(x7);
		x4.addRight(x8);
		//   1
		//  2      3
		// 4  5  6
		//7 8
		return x1;
	}
	
	public BTree[] BuildBtreeList() {
		BTree x1 = new BTree(1);
		BTree x2 = new BTree(2);
		BTree x3 = new BTree(3);
		BTree x4 = new BTree(4);
		BTree x5 = new BTree(5);
		BTree x6 = new BTree(6);
		BTree x7 = new BTree(7);
		BTree x8 = new BTree(8);
		x1.addLeft(x2);
		x1.addRight(x3);
		
		x2.addLeft(x4);
		x2.addRight(x5);
		
		x3.addLeft(x6);
		x4.addLeft(x7);
		x4.addRight(x8);
		//   1
		//  2      3
		// 4  5  6
		//7 8
		BTree[] xList = {x1,x6,x3};
		return  xList;
	}

	
	/*非递归解决二叉树遍历 前序中序后序 前序 TODO*/
	public void NodiguiiNode(BTree nodeBTree) {
		Stack st = new Stack<BTree>();
		st.push(nodeBTree);
		int i=0;
		while (!st.isEmpty()&&i<=20) {
			i++;
			BTree nodeX = (BTree) st.pop();
			System.out.print(nodeX.V);
			if(nodeX.right != null) {
				st.push(nodeX.right);
			}
			if(nodeX.left != null) {
				st.push(nodeX.left);
			}
			
		}
		System.err.print("\n");
	}
	
	/*非递归解决二叉树遍历 前序中序后序 前序 TODO*/
	public void NoDiguiStardNode(BTree node) {
		Stack st = new Stack<BTree>();
		st.push(node);
		while (!st.isEmpty()) {
			BTree nodex = (BTree)st.pop(); 
			if (nodex!= null) {
				if (nodex.left != null) {st.push(nodex.left);}
				if (nodex.right != null) {st.push(nodex.right);}
				st.push(nodex);
				st.push(null);
			}else {
				BTree nodetmp = (BTree)st.pop(); 
				System.err.print(nodetmp.V);

			}
		
		}
		System.err.print("\n");
	}
	
	
	/*层序遍历二叉树 广度遍历二叉树*/
	public void printBFSNode(BTree nodeBTree) {
		Queue<BTree> queue = new LinkedList<BTree>();
		Stack<BTree> st = new Stack<BTree>();

		queue.add(nodeBTree);
		st.add(nodeBTree.left);
		st.add(nodeBTree.right);
		int i =1;
		while (!queue.isEmpty() &&!st.isEmpty() && i<=20) {
				nodeBTree = queue.poll();
				System.err.print(nodeBTree.V);
				if( nodeBTree.left != null) {
					queue.offer(nodeBTree.left);
				}
				if( nodeBTree.right != null) {
					queue.offer(nodeBTree.right);	
				}	
			i++;
		}
		System.err.print("\n");

	}
	
	//       1
	//   2      3
	// 4  5   6   
	//7 8
	// 翻转二叉树
	//  	 1
	//   3      2
	// 6     5    4
	//			8   7											
	public void Swaplf(BTree t) {
		BTree tmpBTree = t.left;
		t.left = t.right;
		t.right = tmpBTree;
		if (t.left !=null) {
			Swaplf(t.left);
		}
		if (t.right !=null) {
			Swaplf(t.right);
		}
	}
	// 判断是不是对称二叉树 一个树的遍历顺序是左右中，一个树的遍历顺序是右左中。 TODO
	public void CheckDuichengBTree(BTree t) {
	}
	
	// 求二叉树最大深度
	public int GetMaxHighBTree(BTree t) {
		if (t==null) {
			return 0;
		}
		
		int lhigh =  1+GetMaxHighBTree(t.left);
		
	    int rhigh =  1+GetMaxHighBTree(t.right);

		
		return  lhigh>rhigh? lhigh:rhigh;
	}
	// 求二叉树最小深度
		public int GetMinHighBTree(BTree t) {
			if (t==null) {
				return 0;
			}
			
			int lhigh =  1+GetMinHighBTree(t.left);
			
		    int rhigh =  1+GetMinHighBTree(t.right);

			
			return  lhigh>rhigh? rhigh:lhigh;
		}	
	// 完全二叉树的节点个数 TODO
	public int GetWanquanBTree(BTree t) {
		return 0;
	}
	
	public int CheckAdvanceBTree(BTree t) {
		if (t== null ) {
			return 0;
		}
	;
		int lh = 	 CheckAdvanceBTree(t.left);
		int rh = 	 CheckAdvanceBTree(t.right);
		if (lh==-1) {
			return -1;
		}
		if (rh==-1) {
			return -1;
		}

		return Math.abs(rh-lh)>1 ? -1:1+ Math.max(lh, rh) ;
	}
	
	
	// 打印所有路径  TODO 注意这里的string 只能是string值传递 引用传递没用
	public void PrintPathBTree(BTree t,ArrayList<List<Integer>> paths, List<Integer> path) {	

		path.add(t.V);
		if (t.left== null && t.right == null ) {
			// 注意这里 用的是深拷贝 即值传递 这样才能回溯
			List<Integer> pathNew = new ArrayList<Integer>();
			pathNew.addAll(path);
			paths.add(pathNew);
			return ;
		}
		if (t.left != null) {
			PrintPathBTree(t.left, paths, path);
			
			// 这里的回溯也很重要
			path.remove(path.size()-1);
		}
		if (t.right != null) {
			PrintPathBTree(t.right, paths, path);
			path.remove(path.size()-1);
		}
		
	}

	public void PrintPathBTreeMain() {
		ArrayList<List<Integer> > paths = new ArrayList<List<Integer> >();
		List<Integer> pathArrayList = new ArrayList();
		BTree baseATree = this.BuildBtree();
		this.PrintPathBTree(baseATree, paths, pathArrayList);

		for (List<Integer>  integer : paths) {
			System.out.println(integer.toString());
		}
	}

	// 左叶子的和
	public void LeftLeafSumV1(BTree t,ArrayList<Integer> arrayList) {
		if (t.left != null && t.left.left==null && t.left.right == null) {
			arrayList.add(t.left.V);
			return ;
		}
		if (t.left != null) {
			LeftLeafSumV1( t.left,arrayList);
		}
		if (t.right != null) {
			LeftLeafSumV1( t.right,arrayList);
	
		}
		return ;
	}
	public int LeftLeafSumV2(BTree t) {
		if (t== null) {
			return 0;
		}
		int midV = 0;
		if (t.left !=null && t.left.left==null && t.left.right == null) {
			midV = t.left.V;
		}
		int lV = LeftLeafSumV2( t.left);
	
		int rV = LeftLeafSumV2( t.right);
		int sum = lV+rV+midV;
		return sum;
	}
	
	public int searchLastLineLeftBFS(BTree t) {
		Queue<BTree> queue = new LinkedList<BTree>();
		int result=0;
		queue.offer(t);
		while (!queue.isEmpty()) {
			int  size = queue.size();
			for (int i = 0; i < size; i++) {
				BTree x = queue.poll();
				if (i==0) {
					result = x.V;
				}
				if(x.left != null) {
					queue.offer(x.left);
				}
				if(x.right != null) {			
					queue.offer(x.right);
				}
			}
			

		}
			
		return result;
	}
	
	// 判断二叉树的路径之和是否存在 num 数字 让其相等
	public boolean ExistPathSum(BTree t, int sum) {
		if (t== null) {
			return false;
		}

		sum = sum-t.V;

		if (sum == 0) {
			//System.out.println("----命中----");
			return true;
		}
		if (sum < 0) {
			//System.out.println("---负数-----");
			return false;
		}
		
		if (t.left!= null) {
			boolean check = ExistPathSum(t.left, sum);
			if (check ) {
				return true;
			}

			//sum = sum +t.left.V;
		}
		if (t.right!= null) {
			Boolean check = ExistPathSum(t.right, sum);
			if (check ) {
				return true;
			}

			//sum = sum + t.right.V;

		}
		return false;
	}
	
	public void LeftLeafSumV1Main() {
		ArrayList<Integer> pathArrayList = new ArrayList();
		BTree baseATree = this.BuildBtree();
		this.LeftLeafSumV1(baseATree, pathArrayList);
		System.out.println(pathArrayList.toString());
		
	}
	
	
	//根据一棵树的中序遍历与后序遍历构造二叉树。 TODO
	public void midbehindTree() {
		
	}
	// 构造最大二叉树
	public void buildMaxTree() {
		
	}
	// 合并二叉树
	public void mergeTree() {
		
	}
	/**
	 *  二叉搜索树中序遍历=有序数组 TODO
	 *  1. BFS 搜固定点
	 *  2. 验证BFS
	 *  3. BFS最小绝对值差 = 中序遍历有序数组最小差
	 *  4. BFS的众数
	 *  5. BFS最近公公祖先
	 *  6. BFS的插入操作
	 *  7. 删除BFS的节点
	 *  8. 修剪BFS
	 *  9. 有序数组转为BFS
	 *  10. BFS转为累加树
	 */

	public void BSTTree() {
		
	}
	// 二叉树最近公共祖先
	public void BTreeSameRootMain() {
		BTree[] bTreeList = this.BuildBtreeList();
		BTree rootTree = bTreeList[0];
		BTree pTree = bTreeList[1];
		BTree qTree = bTreeList[2];
		BTree goalTree = this.BTreeSameRoot(rootTree,pTree, qTree);
		BTree retTree = this.BTreeSameRoot(rootTree, pTree, qTree);
		System.out.format("\n%s and %s sameRoot is  %s\n",pTree.V, qTree.V, retTree.V);
		System.out.println(2.0-1.1);
		System.out.println(1.0-0.1);
		int[] xList = {1,-1,3,5,-7,-10};
		int j = xList.length-1;
		for (int i = 0; i < xList.length; i++) {
			if (xList[i] > 0) {
				continue;
			}
			if (xList[i] < 0) {
				xList[i+1] = xList[j];
				xList[j] = xList[i];
				j--;
			}
			
			if (i>= j) {
				break;
			}
		}
		
		
		System.out.println(Arrays.toString(xList));


	}
	
	public BTree BTreeSameRoot(BTree root,BTree pTree,BTree qTree) {
		if (root ==pTree || root == qTree || root == null) {
			return root;
		}
		BTree leftT =   BTreeSameRoot( root.left, pTree, qTree);
		BTree rightT =   BTreeSameRoot( root.right, pTree, qTree);
	    if (leftT != null && rightT != null) {
			return  root;
		}
	    if (leftT == null) {
			return  rightT;
		}
	   
		return  leftT;

		

	}
	
	public static void main(String[] args) {
	BTree testTree = new BTree(0);
	BTree baseBTree = testTree.BuildBtree();
	int[] xList = {1,2,2,3,4,4,3};
	int[] xList1 = {1,2,3,4,5,6,7,8};

	//       1
	//   2      3
	// 4  5  6
	//7 8
	System.err.println("----层序遍历---");
	testTree.printBFSNode(baseBTree);
	System.err.println("----前序遍历---");
	testTree.NodiguiiNode(baseBTree);
	System.err.println("----翻转二叉遍历---");
	testTree.Swaplf(baseBTree);
	testTree.printBFSNode(baseBTree);
	System.err.println("----统一非递归迭代二叉遍历---");
	testTree.NoDiguiStardNode(baseBTree);
	System.err.println("----数组转二叉树层序遍历---");
	BTree retBTree = testTree.BuildBtreeBFS(xList);
	testTree.printBFSNode(retBTree);
	testTree.NodiguiiNode(retBTree);
	testTree.NoDiguiStardNode(retBTree);
	System.err.println("----二叉树求最大高度---");
	BTree btreeHigh = testTree.BuildBtreeBFS(xList1);
	System.err.println(	testTree.GetMaxHighBTree(retBTree));
	System.err.println(	testTree.GetMaxHighBTree(btreeHigh));
	System.err.println(	testTree.GetMaxHighBTree(baseBTree));
	System.err.println("----二叉树求最小高度---");
	System.err.println(	testTree.GetMinHighBTree(retBTree));
	System.err.println(	testTree.GetMinHighBTree(btreeHigh));
	System.err.println(	testTree.GetMinHighBTree(baseBTree));
	System.err.println("----求是否平衡二叉树---");
	System.err.println(	testTree.CheckAdvanceBTree(retBTree));
	System.err.println(	testTree.CheckAdvanceBTree(btreeHigh));
	System.err.println(	testTree.CheckAdvanceBTree(baseBTree));
	System.err.println("----输出所有路径---");
	testTree.PrintPathBTreeMain();
	System.err.println("----输出左叶子之和---");
	testTree.LeftLeafSumV1Main();
	System.err.println(testTree.LeftLeafSumV2(baseBTree));
	System.err.println("----输出最后一行最左叶子---");
	System.err.println(testTree.searchLastLineLeftBFS(btreeHigh));
	System.err.println("----输出路径之和是否相等---");
	System.err.println(testTree.ExistPathSum(testTree.BuildBtree(),82));
	System.err.println("----输出二叉树公共祖先---");
	testTree.BTreeSameRootMain();

	}
}