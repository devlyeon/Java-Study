package ch03;

// 04-Calc
public class Calc {

	public static void main(String[] args) {
		double sum = 0;
		
		for (int i = 0; i < args.length; i++) {
			sum += Integer.parseInt(args[i]);
		}
		
		System.out.println("합계 : " + sum);
	}

}
