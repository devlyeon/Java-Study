package ch05;

public class Report2 {

	public static void main(String[] args) {
		int i, j;
		double key;
		double[] list = new double[args.length];
		
		// 실수 변환
		for (i = 0; i < args.length; i++) {
			list[i] = Double.parseDouble(args[i]);
		}
		
		// 정렬 (삽입 정렬)
	    for (i = 1; i < list.length; i++) {
	        key = list[i];
	        for (j = i - 1; j >= 0 && list[j] > key; j--)
	            list[j + 1] = list[j];
	        list[j + 1] = key;
	    }
	    
	    // 출력
	    System.out.print("sort 결과:");
	    for (i = 0; i < list.length; i++) {
	    	System.out.print(" " + list[i]);
	    }
	    System.out.print("\n");
	}

}
