package main;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;

import entity.Player;
import object.SuperObject;
import tile.TileManager;

public class GamePanel extends JPanel implements Runnable{
	// Screen Settings
	final int originalTileSize = 16;
	final int scale = 3;
	
	public final int tileSize = originalTileSize * scale;
	public final int maxCol = 16;
	public final int maxRow = 12;
	public final int screenWidth = tileSize * maxCol;
	public final int screenHeight = tileSize * maxRow;
	
	// World Settings
	public final int worldMaxCol = 50;
	public final int worldMaxRow = 50;
	public final int worldWidth = tileSize * worldMaxCol;
	public final int worldHeight = tileSize * worldMaxRow;
	
	
	TileManager tileM = new TileManager(this);
	KeyHandler keyH = new KeyHandler();
	Thread gameThread;
	public CollisionChecker cC = new CollisionChecker(this);
	public Player player = new Player(this, keyH);
	public AssetSetter as = new AssetSetter(this);
	public SuperObject objects[] = new SuperObject[10];
	
	//FPS
	public static int fps = 120;
	
	public void startGameThread() {
		gameThread = new Thread(this);
		gameThread.start();
	}
	
	public void setUpGame() {
		as.setObject();
	}
	
	
	public GamePanel() {
		this.setPreferredSize(new Dimension(screenWidth, screenHeight));
		this.setBackground(Color.black);
		this.setDoubleBuffered(false);
		this.addKeyListener(keyH);
		this.setFocusable(true);
	}



	@Override
	public void run() {
		
		double drawInterval = 1000000000/fps;
		double lastTime = System.nanoTime();
		double currentTime;
		double delta = 0;
		
		
		while(gameThread != null) {
			
			currentTime = System.nanoTime();
			delta += (currentTime - lastTime) / drawInterval;
			
			while(delta >= 1) {
				update();
				repaint();
				delta--;
			}
			
//			if(timer >= 1000000000) {
//				//System.out.println("FPS: " + drawCount);
//				timer = 0;
//				drawCount = 0;
//			}
			
			lastTime = currentTime;
		}
	}
	
	public void update() {
		player.update();
	}
	
	public void paintComponent(Graphics g) {
		
		super.paintComponent(g);
		
		Graphics2D g2 = (Graphics2D) g;
		
		
		tileM.draw(g2);
		
		for(int i = 0; i < objects.length; i++) {
			if(objects[i] != null) {
				objects[i].draw(g2, this);
			}
		}
		
		player.draw(g2);
		
		
		g2.dispose();
		
		
	}
	
	
	
	
	

}
