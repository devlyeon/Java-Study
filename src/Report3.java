
public class Report3 {

	public static void main(String[] args) {
		int lower[] = new int[26];
		int upper[] = new int[26];
		
		String sample = "One of the Republic of Korea's universities is Hansung University.";
		
		for (int i = 0; i < sample.length(); i++) {
			char a = sample.charAt(i);
			if (a > 64 && a < 91)
				upper[a - 65]++;
			else if (a > 96 && a < 123)
				lower[a - 97]++;
		}
		
		char lowerChar = 'a';
		char upperChar = 'A';
		int sum = 0;
		for (int i = 0; i < 26; i++) {
			sum = lower[i] + upper[i];
			System.out.print(lowerChar + "=" + lower[i] + "개 ");
			System.out.print(upperChar + "=" + upper[i] + "개 ");
			System.out.print(lowerChar + "+" + upperChar + "의 합은 " + sum + "개\n");
			lowerChar++;
			upperChar++;
		}
	}

}
