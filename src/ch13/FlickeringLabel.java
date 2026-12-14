package ch13;

import java.awt.Color;

import javax.swing.*;

public class FlickeringLabel extends JLabel implements Runnable {
	public FlickeringLabel(String text) {
		super(text);
		setOpaque(true);
		
		Thread th = new Thread(this);
		th.start();
	}
	
	public void run() {
		int n = 0;
		while (true) {
			if (n == 0) {
				setBackground(Color.YELLOW);
				n = 1;
			}
			else {
				setBackground(Color.GREEN);
				n = 0;
			}
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				return;
			}
		}
	}
}
