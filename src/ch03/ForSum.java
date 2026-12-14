package ch03;

// 01-ForSum
public class ForSum {

	public static void main(String[] args) {
		// Sum
		int i, sum = 0;
		int odd_sum = 0, even_sum = 0;
		for (i = 100; i >= 0; i--) {
			sum += i;
			if (i % 2 == 0) even_sum += i;
			else odd_sum += i;
		}
		System.out.println("for sum : " + sum);
		System.out.println("for odd sum : " + odd_sum);
		System.out.println("for even sum : " + even_sum);
		
		i = 0;
		sum = 0;
		while (i < 100) {
			i++;
			sum += i;
		}
		System.out.println("while sum : " + sum);
		
		i = 0;
		sum = 0;
		do {
			i++;
			sum += i;
		} while (i < 100);
		System.out.println("do-while sum : " + sum);
		
		// Alphabet
		char temp;
		for (temp = 'a'; temp <= 'z'; temp++)
			System.out.print(temp + " ");
		
		System.out.println();
		
		temp = 'a';
		while (temp <= 'z') {
			System.out.print(temp + " ");
			System.out.print((char)(temp - 32) + " ");
			temp++;
		}
		
		System.out.println();
		
		temp = 'a';
		do {
			System.out.print(temp + " ");
			System.out.print((char)(temp - 32) + " ");
			temp++;
		} while (temp <= 'z');
		
		System.out.println();
		
		// 2jong-loop
		int a, b;
		for (a = 1; a <= 9; a++) {
			for (b = 1; b <= 9; b++)
				System.out.print(a + "*" + b + "=" + a*b + "\t");
			System.out.println();
		}
		
		System.out.println();
		
		// continue
		a = 0;
		b = 0;
		for (a = 1; a <= 9; a++) {
			if (a == 5) continue;
			for (b = 1; b <= 9; b++)
				System.out.print(a + "*" + b + "=" + a*b + "\t");
			System.out.println();
		}
	}

}
