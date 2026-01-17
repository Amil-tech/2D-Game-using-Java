package main;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener{
	
	public boolean upPress, downPress, leftPress, rightPress;
	
	@Override
	public void keyTyped(KeyEvent e) {
	}

	@Override
	public void keyPressed(KeyEvent e) {
		
		int codeNum = e.getKeyCode();
		
		if(codeNum == KeyEvent.VK_W) upPress = true;
		if(codeNum == KeyEvent.VK_D) rightPress = true;
		if(codeNum == KeyEvent.VK_A) leftPress = true;
		if(codeNum == KeyEvent.VK_S) downPress = true;
		
	}

	@Override
	public void keyReleased(KeyEvent e) {

		int codeNum = e.getKeyCode();
		
		if(codeNum == KeyEvent.VK_W) upPress = false;
		if(codeNum == KeyEvent.VK_D) rightPress = false;
		if(codeNum == KeyEvent.VK_A) leftPress = false;
		if(codeNum == KeyEvent.VK_S) downPress = false;
		
	}

}
