package entity.object;

import main.GamePanel;

public class OBJ_Boots extends OBJ {

	public static final String objName = "Boots";
	
	public OBJ_Boots(GamePanel gp) {
		super(gp);
		name = objName;
		image = setup("/objects/boots", gp.tileSize, gp.tileSize);
	}
}
