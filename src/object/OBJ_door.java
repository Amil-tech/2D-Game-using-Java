package object;

import java.io.IOException;

import javax.imageio.ImageIO;

public class OBJ_door extends SuperObject{
	
	public OBJ_door() {
		
		try {
			name = "door";
			image = ImageIO.read(getClass().getResourceAsStream("/objects/door.png"));
		} catch (IOException e) {
			e.printStackTrace();
		}
		collision = true;
	}

}
