import java.util.StringTokenizer;

public class Report4 {

	public static void main(String[] args) {
		String data = "2.0*3.0-((4.0+5.0)*2.0)-4.0+4.0=";
		StringTokenizer tokens = new StringTokenizer(data, "+-*/()=", true);
		while (tokens.hasMoreTokens()) {
			System.out.print(tokens.nextToken() + " ");
		}
		System.out.println();
		
		StringTokenizer nums = new StringTokenizer(data, "+-*/()=");
		double sum = 0;
		while (nums.hasMoreTokens()) {
			sum += Double.parseDouble(nums.nextToken());
		}
		System.out.println("숫자들의 합: " + sum);
	}

}
