package h3;

public class H3_main {
	public static void main(String[] args) {
		int[][] einheiten;
		int input = 2345;
		einheiten = new int [2][15];
		einheiten[0][0] = 50000;
		einheiten[0][1] = 20000;
		einheiten[0][2] = 10000;
		einheiten[0][3] = 5000;
		einheiten[0][4] = 2000;
		einheiten[0][5] = 1000;
		einheiten[0][6] = 500;
		einheiten[0][7] = 200;
		einheiten[0][8] = 100;
		einheiten[0][9] = 50;
		einheiten[0][10] = 20;
		einheiten[0][11] = 10;
		einheiten[0][12] = 5;
		einheiten[0][13] = 2;
		einheiten[0][14] = 1;
		
		System.out.println("Input: " + input);
		System.out.println("Erste Zeile: ");
		for (int i = 0; i < 15; i++) {
			System.out.print(einheiten[0][i] + " ");}
		
		for(int k = 0; k < 15; k++) {
			int anzahl = input / einheiten[0][k];
			input = input % einheiten[0][k];
			einheiten[1][k] = anzahl;
		}
		
		
		System.out.println("");
		System.out.println("Zweite Zeile: ");
		for (int j = 0; j < 15; j++) {
			System.out.print(einheiten[1][j] + " ");}
	}
}