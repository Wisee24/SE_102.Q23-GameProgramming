package entity.object;

import main.GamePanel;

public class OBJ_Shield_Wood extends OBJ {
	public static final String objName = "Wood Shield";

	public OBJ_Shield_Wood(GamePanel gp) {
		super(gp);
		type = Type.SHIELD;
		name = objName;
		image = setup("/objects/shield_wood", gp.tileSize, gp.tileSize);
		defenseValue = 1;
		description = "[" + name + "]\nMade by wood.";
		price = 35;
	}

}
