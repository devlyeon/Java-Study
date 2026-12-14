package ch03;

// 03-IrregularArray
public class IrregularArray {
	
	static int[][] makeArray() {
		int temp[][] = new int[4][];
		for (int i = 0; i < temp.length; i++) {
			temp[i] = new int[i + 3];
			for (int j = 0; j < temp[i].length; j++) {
				temp[i][j] = ((i + 1) * 10) + j;
			}
		}
		return temp;
	}

	public static void main(String[] args) {
		int intArray[][];
		intArray = makeArray();
		for (int i = 0; i < intArray.length; i++) {
			for (int j = 0; j < intArray[i].length; j++) {
				System.out.print(intArray[i][j] + " ");
			}
			System.out.println("");
		}
	}

}
