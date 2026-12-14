package ch13;

import java.awt.*;

import javax.swing.*;

public class FilckeringLabelEx extends JFrame {

	public FilckeringLabelEx() {
		setTitle("FilckeringLabelEx 예제");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		Container c = getContentPane();
		c.setLayout(new FlowLayout());
			
		FlickeringLabel fLabel = new FlickeringLabel("깜빡");
		JLabel label = new JLabel("안깜빡");
		FlickeringLabel fLabel2 = new FlickeringLabel("여기도 깜빡");

		c.add(fLabel);
		c.add(label);
		c.add(fLabel2);
			
		setSize(300, 150);
		setVisible(true);
	}
		
	public static void main(String[] args) {
		new FilckeringLabelEx();
	}
}
