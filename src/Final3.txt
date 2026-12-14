import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.StringTokenizer;

public class Final3 extends JFrame {

	public class GStack<T> {
		int tos;
		Object[] stack;
		public GStack() {
			tos = 0;
			stack = new Object[50];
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

	private String[] numLabels = {"7", "8", "9", "/", "4", "5", "6", "*", "1", "2", "3", "-", "0", ".", "=", "+"}; // 숫자 + 사칙연산
	private String[] etcLabels = {"(", ")", "^", "C", "CE"}; // 특수 동작

	public Final3() {
		setTitle("공학용 계산기");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		Container c = getContentPane();
		c.setLayout(new BorderLayout(5, 5));

		c.add(display, BorderLayout.NORTH);

		JPanel buttonPanel = new JPanel(new GridLayout(0, 4, 5, 5));
		ButtonHandler handler = new ButtonHandler();

		for (String label : numLabels) {
			JButton b = new JButton(label);
			b.addActionListener(handler);
			buttonPanel.add(b);
		}
		for (String label : etcLabels) {
			JButton b = new JButton(label);
			b.addActionListener(handler);
			buttonPanel.add(b);
		}

		c.add(buttonPanel, BorderLayout.CENTER);

		setSize(320, 400);
		setLocationRelativeTo(null);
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
				default:
					display.setText(display.getText() + cmd);
					break;
			}
		}
	}

	private boolean isOpra(String s) {
		return s.equals("+") || s.equals("-") || s.equals("*") || s.equals("/") || s.equals("^");
	}

	private int priority(String token) {
		if (token.equals("^")) return 3;
		if (token.equals("*") || token.equals("/")) return 2;
		return 1;
	}

	private void calculate() {
		String data = display.getText() + "=";

		GStack<String> op = new GStack<String>();
		StringBuilder postfix = new StringBuilder();

		StringTokenizer tokens = new StringTokenizer(data, "+-*/^()=", true);
		while (tokens.hasMoreTokens()) {
			String token = tokens.nextToken();
			if (token.isEmpty() || token.equals("=")) {
				continue;
			}

			if (isOpra(token)) {
				int currentPriority = priority(token);
				boolean isExp = token.equals("^");
				while (true) {
					String top = op.pop();
					if (top == null) break;
					if (top.equals("(")) {
						op.push(top);
						break;
					}
					int topPriority = priority(top);
					if ((isExp && (topPriority <= currentPriority)) || (!isExp && (topPriority < currentPriority))) {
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
			if (isOpra(token)) {
				double b = values.pop();
				double a = values.pop();
				switch (token) {
					case "+": values.push(a + b); break;
					case "-": values.push(a - b); break;
					case "*": values.push(a * b); break;
					case "/": values.push(a / b); break;
					case "^": values.push(Math.pow(a, b)); break;
				}
			} else {
				values.push(Double.parseDouble(token));
			}
		}
		display.setText(String.valueOf(values.pop()));
	}

	public static void main(String[] args) {
		new Final3();
	}
}