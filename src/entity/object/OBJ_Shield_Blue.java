package entity.object;

import main.GamePanel;

public class OBJ_Shield_Blue extends OBJ {
	public static final String objName = "Blue Shield";

	public OBJ_Shield_Blue(GamePanel gp) {
		super(gp);
		type = Type.SHIELD;
		name = objName;
		image = setup("/objects/shield_blue", gp.tileSize, gp.tileSize);
		defenseValue = 2;
		description = "[" + name + "]\nA shiny blue shield.";
		price = 250;
	}

}
