import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Report7 extends JFrame implements ActionListener {
	int lineCount;

	JButton delete = new JButton("삭제");
	JPanel displayBottom = new JPanel();

	public Report7() {
		setTitle("Report7");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(400, 450);
		setVisible(true);
	}

	public void init() {
		delete.addActionListener(this);

		BorderLayout aaa = new BorderLayout();
		FlowLayout bbb = new FlowLayout();

		Container root = getContentPane();
		root.setLayout(aaa);
		root.setBackground(Color.white);

		displayBottom.setLayout(bbb);
		displayBottom.setBackground(Color.white);
		displayBottom.add(delete);
		root.add(displayBottom, BorderLayout.SOUTH);
		setContentPane(root);

		lineCount = 10;
		delete.setEnabled(true);
		repaint();
	}

	public void paint(Graphics screen) {
		super.paint(screen);
		Graphics2D screen2D = (Graphics2D) screen;
		screen2D.setColor(Color.BLACK);

		screen2D.drawOval(60, 80, 20, 20); // 머리
		if (lineCount >= 1) screen2D.drawLine(70, 100, 70, 115); // 몸통 (위)
		if (lineCount >= 2) screen2D.drawLine(70, 115, 70, 130); // 몸통 (아래)
		if (lineCount >= 3) screen2D.drawLine(70, 110, 60, 110); // 왼팔 (안쪽)
		if (lineCount >= 4) screen2D.drawLine(70, 110, 80, 110); // 오른팔 (안쪽)
		if (lineCount >= 5) screen2D.drawLine(60, 110, 50, 110); // 왼팔 (바깥쪽)
		if (lineCount >= 6) screen2D.drawLine(80, 110, 90, 110); // 오른팔 (바깥쪽)
		if (lineCount >= 7) screen2D.drawLine(70, 130, 62, 140); // 왼 다리 (위)
		if (lineCount >= 8) screen2D.drawLine(70, 130, 78, 140); // 오른 다리 (위)
		if (lineCount >= 9) screen2D.drawLine(62, 140, 55, 150); // 왼 다리 (아래)
		if (lineCount >= 10) screen2D.drawLine(78, 140, 85, 150); // 오른 다리 (아래)
	}

	public void actionPerformed(ActionEvent event) {
		String typed = event.getActionCommand();
		if (typed.equals("삭제")) {
			if (lineCount > 0) {
				lineCount--;
				repaint();
			}
			if (lineCount == 0) {
				delete.setEnabled(false);
			}
		}
	}

	public static void main(String[] args) {
		Report7 r = new Report7();
		r.init();
	}
}
