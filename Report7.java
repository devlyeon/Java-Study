import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Report7 extends JFrame {
	private HangmanPanel panel = new HangmanPanel();
	private JButton deleteBtn = new JButton("삭제");
	// 남아 있는 직선 개수 (처음 10개)
	private int lineCount = 10;

	public Report7() {
		setTitle("Hangman");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		Container c = getContentPane();
		c.setLayout(new BorderLayout());

		c.add(panel, BorderLayout.CENTER);

		JPanel btnPanel = new JPanel();
		btnPanel.setBackground(Color.LIGHT_GRAY);
		btnPanel.add(deleteBtn);
		c.add(btnPanel, BorderLayout.SOUTH);

		deleteBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (lineCount > 0) {
					lineCount--;
					panel.repaint();
				}
				// 직선이 모두 사라지고 원만 남으면 버튼 비활성화
				if (lineCount == 0)
					deleteBtn.setEnabled(false);
			}
		});

		setSize(300, 400);
		setVisible(true);
	}

	class HangmanPanel extends JPanel {
		public void paintComponent(Graphics g) {
			super.paintComponent(g);
			g.setColor(Color.BLACK);

			// 원(머리)은 항상 그려짐
			g.drawOval(115, 40, 70, 70);

			// 직선 10개 (삭제 시 뒤에서부터 하나씩 사라짐)
			if (lineCount >= 1)  g.drawLine(150, 110, 150, 120); // 목
			if (lineCount >= 2)  g.drawLine(150, 120, 150, 200); // 몸통
			if (lineCount >= 3)  g.drawLine(150, 130, 100, 170); // 왼팔 (위)
			if (lineCount >= 4)  g.drawLine(150, 130, 200, 170); // 오른팔 (위)
			if (lineCount >= 5)  g.drawLine(100, 170, 90, 200);  // 왼팔 (아래)
			if (lineCount >= 6)  g.drawLine(200, 170, 210, 200); // 오른팔 (아래)
			if (lineCount >= 7)  g.drawLine(150, 200, 110, 260); // 왼다리 (위)
			if (lineCount >= 8)  g.drawLine(150, 200, 190, 260); // 오른다리 (위)
			if (lineCount >= 9)  g.drawLine(110, 260, 100, 300); // 왼다리 (아래)
			if (lineCount >= 10) g.drawLine(190, 260, 200, 300); // 오른다리 (아래)
		}
	}

	public static void main(String[] args) {
		new Report7();
	}
}
