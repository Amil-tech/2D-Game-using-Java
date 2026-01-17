package main;

import javax.swing.JFrame;

public class Main {

	public static void main(String[] args) {
		
		JFrame frame = new JFrame();
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setResizable(false);
		frame.setTitle("2D adventure");
		
		GamePanel panel = new GamePanel();
		frame.add(panel);
		frame.pack();
		
		panel.setUpGame();
		panel.startGameThread();
		
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);

		
	}

}
