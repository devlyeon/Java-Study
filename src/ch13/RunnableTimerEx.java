package ch13;

import java.awt.*;

import javax.swing.*;

public class RunnableTimerEx extends JFrame {
	public RunnableTimerEx() {
		setTitle("RunnableTimerEx 예제");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		Container c = getContentPane();
		c.setLayout(new FlowLayout());
		
		JLabel timerLabel = new JLabel();
		timerLabel.setFont(new Font("Gothic", Font.ITALIC, 80));
		
		TimerRunnable runnable = new TimerRunnable(timerLabel);
		Thread th = new Thread(runnable);
		c.add(timerLabel);
		
		setSize(300, 150);
		setVisible(true);
		
		th.start();
	}
	
	public static void main(String[] args) {
		new ThreadTimerEx();
	}
}