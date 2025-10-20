package DynamicPro;

import javax.xml.xpath.XPath;

class DynamicPro {
	public int Fbnq(int idx) {
		if (idx == 1) {
			return 1;
		}
		if (idx == 0) {
			return 0;

		}
		int c = Fbnq(idx - 1) + Fbnq(idx - 2);
		return c;
	}

	private void Fbnqout() {
		int x = Fbnq(6);
		System.out.println(x);
	}

	public int Palouti(int n) {
		// f1 =1 f2 =2 f3=3 f4 
		return Palouti(n-2)+Palouti(n-1);
				
	}
	
	
	public static void main(String[] args) {
		DynamicPro x = new DynamicPro();
		x.Fbnqout();
	}

}