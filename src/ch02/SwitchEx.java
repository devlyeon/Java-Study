package ch02;

import java.util.Scanner;

// 07-SwitchEx
public class SwitchEx {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int a = 20, b = 5, result = 0;
		
		System.out.print("연산자를 입력하세요: ");
		String oper = scanner.next();
		switch (oper) {
		case "+":
			result = a + b;
			break;
		case "-":
			result = a - b;
			break;
		case "*":
			result = a * b;
			break;
		case "/":
			result = a / b;
			break;
		case "%":
			result = a % b;
			break;
		}
		System.out.println(a + " " + oper + " " + b + "의 값은 " + result + "입니다.");
		
		scanner.close();
	}
}
