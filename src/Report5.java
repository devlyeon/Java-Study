import java.util.StringTokenizer;

public class Report5 {
	
	public class GStack<T> {
		int tos;
		Object[] stack;
		public GStack() {
			tos = 0;
			stack = new Object[10];
		}
		public void push(T item) {
			if (tos == 10) return;
			stack[tos] = item;
			tos++;
		}
		public T pop() {
			if (tos == 0) return null;
			tos--;
			return (T)stack[tos];
		}
	}
	
	public Report5() {
		String data = "2.0*3.0-((4.0+5.0)*2.0)-4.0+4.0=";
		
		GStack<String> op = new GStack<String>();
		StringBuilder postfix = new StringBuilder();

		StringTokenizer tokens = new StringTokenizer(data, "+-*/()=", true);
		while (tokens.hasMoreTokens()) {
			String token = tokens.nextToken();
			if (token.isEmpty() || token.equals("=")) {
				continue;
			}

			if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
				int currentPriority = (token.equals("*") || token.equals("/")) ? 2 : 1;
				while (true) {
					String top = op.pop();
					if (top == null) break;
					if (top.equals("(")) {
						op.push(top);
						break;
					}
					int topPriority = (top.equals("*") || top.equals("/")) ? 2 : 1;
					if (topPriority < currentPriority) {
						op.push(top);
						break;
					}
					postfix.append(top + " ");
				}
				op.push(token);
			} else if (token.equals("(")) {
				op.push(token);
			} else if (token.equals(")")) {
				while (true) {
					String top = op.pop();
					if (top == null || top.equals("(")) break;
					postfix.append(top + " ");
				}
			} else {
				postfix.append(token + " ");
			}
		}

		while (true) {
			String top = op.pop();
			if (top == null) break;
			postfix.append(top + " ");
		}

		String postfixResult = postfix.toString();
		System.out.println("postfix으로 변환한 결과: " + postfixResult);

		GStack<Double> values = new GStack<Double>();
		StringTokenizer postTokens = new StringTokenizer(postfixResult);
		while (postTokens.hasMoreTokens()) {
			String token = postTokens.nextToken();
			if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
				double b = values.pop();
				double a = values.pop();
				switch (token) {
					case "+": values.push(a + b); break;
					case "-": values.push(a - b); break;
					case "*": values.push(a * b); break;
					case "/": values.push(a / b); break;
				}
			} else {
				values.push(Double.parseDouble(token));
			}
		}
		System.out.println("계산 결과: " + values.pop());
	}
	
	public static void main(String[] args) {
		new Report5();
	}

}
