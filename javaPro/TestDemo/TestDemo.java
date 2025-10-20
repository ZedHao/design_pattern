package TestDemo;


class TestDemo{
	int V;
	TestDemo vDemo;

	
	public int searchN(Double n) {
		if (t== null) {
			return 0;
		}
		int midV = 0;
		if (t.left !=null && t.left.left==null && t.left.right == null) {
			midV = t.left.V;
		}
		int lV = LeftLeafSum( t.left);
	
		int rV = LeftLeafSum( t.right);
		int sum = lV+rV+midV;
		return sum;
	}
		// ++1 [1,2,3,5,3,2,1]	
	public static void main(String[] args) {
		TestDemo testDemo =new TestDemo();
		double x = 14.567;
		int powY = testDemo.searchN(x);
		System.out.println(powY);

		System.out.println(Math.pow(2, powY));

	}
}