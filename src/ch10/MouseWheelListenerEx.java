package ch10;

import javax.swing.*;
import java.awt.event.*;
import java.awt.*;

public class MouseWheelListenerEx extends JFrame { 
	public MouseWheelListenerEx() {
		setTitle("Click and DoubleClick 예제");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		Container c = getContentPane();
		c.addMouseWheelListener(new MyMouseWheelListener());
		setSize(300,200);
		setVisible(true);
	}
	
	class MyMouseWheelListener implements MouseWheelListener {
		public void mouseWheelMoved(MouseWheelEvent e) {
			int r = 0, g = 0, b = 0;
			if(e.getWheelRotation() > 0) {
				r++;
				g++;
				b++;
				Component c = (Component)e.getSource(); 
				c.setBackground(new Color(r,b,g)); 
			} else {
				
			}
		}
	}
	public static void main(String [] args) {
		new MouseWheelListenerEx();
	}
}