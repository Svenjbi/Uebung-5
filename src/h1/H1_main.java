package h1;

public class H1_main {

	public static void main(String[] args) {
		int[] myArray =  {1,6,12,23,45,62};
		System.out.println("Vorher: ");
		for (int vorher : myArray) {
			System.out.print(vorher + " ");
		}
		for (int i = 0; i < myArray.length / 2; i++) {
			
			int temp = myArray[i];
			myArray[i] = myArray[myArray.length - 1 - i];
			myArray[myArray.length - 1 - i] = temp;
		}
		System.out.println("");
		System.out.println("Nachher: ");
		
		for (int nachher : myArray) {
			System.out.print(nachher + " ");
		}

	}

}
