package main;

import object.OBJ_chest;
import object.OBJ_door;
import object.OBJ_key;

public class AssetSetter {
	
	GamePanel gp;
	
	public AssetSetter(GamePanel gp) {
		this.gp = gp;
	}
	
	public void setObject() {
		
		gp.objects[0] = new OBJ_key();
		gp.objects[0].worldX = 23 * gp.tileSize;
		gp.objects[0].worldY = 7 * gp.tileSize;
		
		gp.objects[1] = new OBJ_key();
		gp.objects[1].worldX = 23 * gp.tileSize;
		gp.objects[1].worldY = 40 * gp.tileSize;
		
		gp.objects[2] = new OBJ_key();
		gp.objects[2].worldX = 37 * gp.tileSize;
		gp.objects[2].worldY = 7 * gp.tileSize;
		
		gp.objects[3] = new OBJ_door();
		gp.objects[3].worldX = 10 * gp.tileSize;
		gp.objects[3].worldY = 9 * gp.tileSize;
		
		gp.objects[4] = new OBJ_door();
		gp.objects[4].worldX = 8 * gp.tileSize;
		gp.objects[4].worldY = 28 * gp.tileSize;
		
		gp.objects[5] = new OBJ_door();
		gp.objects[5].worldX = 12 * gp.tileSize;
		gp.objects[5].worldY = 22 * gp.tileSize;
		
		gp.objects[6] = new OBJ_chest();
		gp.objects[6].worldX = 10 * gp.tileSize;
		gp.objects[6].worldY = 7 * gp.tileSize;
		
	}
	
}
