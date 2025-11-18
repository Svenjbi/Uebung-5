package h2;

public class H2_main {

	public static void main(String[] args) {
		int n = 953982;
		int digits = 0;
		int[] a = {0,0,0,0,0,0,0,0,0};
		int tempn = n;
		if (n == 0) {
			digits = 1;
		}else {
			while (tempn > 0) {
				digits ++;
				tempn = tempn / 10;
			}
		}
		System.out.println("Ziffern: " + digits);
		System.out.println("Zahl n: " + n);
		
		int index = 8;
		
		if (n == 0) {
			a[8] = 0;
		}else {
			while (n > 0 && index >= 0) {
				int letzteZiffer = n % 10;
				a[index] = letzteZiffer;
				n = n / 10;
				index--;
			}
			
		}

		
        System.out.print("Inhalt von a: ");
        for (int i = 0; i < a.length; i++) {
            System.out.print("[" + a[i] + "]");}
	

	}

}
