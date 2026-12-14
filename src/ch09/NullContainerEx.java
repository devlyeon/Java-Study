package ch09;

import java.awt.*;
import javax.swing.*;

public class NullContainerEx extends JFrame {
	
	public NullContainerEx() {
		setTitle("NullContainerEx");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		
		
		setSize(300, 200);
		setVisible(true);
	}
	
	public static void main(String[] args) {
		new NullContainerEx();
	}

}
