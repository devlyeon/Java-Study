import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.StringTokenizer;

public class Report6 extends JFrame {

	public class GStack<T> {
		int tos;
		Object[] stack;
		public GStack() {
			tos = 0;
			stack = new Object[50]; // 공학용 계산을 위해 용량 넉넉히 확장
		}
		public void push(T item) {
			if (tos == stack.length) return;
			stack[tos] = item;
			tos++;
		}
		public T pop() {
			if (tos == 0) return null;
			tos--;
			return (T)stack[tos];
		}
	}

	private JTextField display = new JTextField(20);

	private String[] func = { "log", "sqrt", "(", ")" };
	private String[] num = { "7", "8", "9", "/", "4", "5", "6", "*", "1", "2", "3", "-", "0", ".", "=", "+" };
	private String[] etc = { "^", "%", "C", "CE" };

	public Report6() {
		setTitle("공학용 계산기");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		Container c = getContentPane();
		c.setLayout(new BorderLayout(5, 5));

		c.add(display, BorderLayout.NORTH);

		JPanel buttonPanel = new JPanel(new GridLayout(0, 4, 5, 5));
		ButtonHandler handler = new ButtonHandler();

		for (int i = 0; i < func.length; i++) {
			JButton b = new JButton(func[i]);
			b.addActionListener(handler);
			buttonPanel.add(b);
		}
		for (int i = 0; i < etc.length; i++) {
			JButton b = new JButton(etc[i]);
			b.addActionListener(handler);
			buttonPanel.add(b);
		}
		for (int i = 0; i < num.length; i++) {
			JButton b = new JButton(num[i]);
			b.addActionListener(handler);
			buttonPanel.add(b);
		}

		c.add(buttonPanel, BorderLayout.CENTER);

		setSize(400, 450);
		setVisible(true);
	}

	class ButtonHandler implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			String cmd = e.getActionCommand();

			switch (cmd) {
				case "=":
					calculate();
					break;
				case "C":
					display.setText("");
					break;
				case "CE":
					String text = display.getText();
					if (text.length() > 0)
						display.setText(text.substring(0, text.length() - 1));
					break;
				case "log":
				case "sqrt":
					display.setText(display.getText() + cmd + "(");
					break;
				default:
					display.setText(display.getText() + cmd);
					break;
			}
		}
	}

	private void calculate() {
		String data = display.getText() + "=";
		
		GStack<String> op = new GStack<String>();
		StringBuilder postfix = new StringBuilder();

		StringTokenizer tokens = new StringTokenizer(data, "+-*/^%()=", true);
		while (tokens.hasMoreTokens()) {
			String token = tokens.nextToken().trim();
			if (token.isEmpty() || token.equals("=")) {
				continue;
			}

			if (isOpra(token)) {
				int currentPriority = priority(token);
				while (true) {
					String top = op.pop();
					if (top == null) break;
					if (top.equals("(")) {
						op.push(top);
						break;
					}
					int topPriority = priority(top);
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
				
			} else if (isFunc(token)) {
				op.push(token);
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

			if (isOpra(token)) {
				double b = values.pop();
				double a = values.pop();
				switch (token) {
					case "+":
						values.push(a + b);
						break;
					case "-":
						values.push(a - b);
						break;
					case "*":
						values.push(a * b);
						break;
					case "/":
						values.push(a / b);
						break;
					case "%":
						values.push(a % b);
						break;
					case "^":
						values.push(Math.pow(a, b));
						break;
				}
			} else if (isFunc(token)) {
				double a = values.pop();
				switch (token) {
					case "sqrt":
						values.push(Math.sqrt(a));
						break;
					case "log":
						values.push(Math.log10(a));
						break;
				}
			} else {
				values.push(Double.parseDouble(token));
			}
		}
		
		display.setText(String.valueOf(values.pop()));
	}

	// 연산자 우선순위 확인. sqrt, log(4) | ^(3) | *,/,%(2) | +,-(1) | (, ) (0)
	private int priority(String token) {
		if (isFunc(token))
			return 4;
		if (token.equals("^"))
			return 3;
		if (token.equals("*") || token.equals("/") || token.equals("%"))
			return 2;
		if (token.equals("+") || token.equals("-"))
			return 1;
		return 0; 
	}

	private boolean isFunc(String s) {
		return s.equals("sqrt") || s.equals("log");
	}

	private boolean isOpra(String s) {
		return s.equals("+") || s.equals("-") || s.equals("*")
				|| s.equals("/") || s.equals("^") || s.equals("%");
	}

	public static void main(String[] args) {
		new Report6();
	}
}