package ch06;

public class MathEx {

	public static void main(String[] args) {
		System.out.println(Math.PI);
		System.out.println(Math.ceil(3.14)); // 올림
		System.out.println(Math.floor(3.14)); // 내림
		System.out.println(Math.sqrt(9)); // 제곱근
		System.out.println(Math.exp(2)); // e의 2승
		System.out.println(Math.round(3.14)); // 반올림
		System.out.println(Math.pow(3.5, 1.7)); // 3.5의 1.7승
		
		System.out.print("이번 주 행운의 번호는 ");
		for (int i = 0; i < 5; i++)
			System.out.print((int)(Math.random() * 45 + 1) + " ");
		System.out.println();
	}

}
