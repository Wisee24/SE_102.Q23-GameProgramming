package entity.object;

import main.GamePanel;

public class OBJ_Sword_Normal extends OBJ {
	public static final String objName = "Normal Sword";

	public OBJ_Sword_Normal(GamePanel gp) {
		super(gp);
		type = Type.SWORD;
		name = objName;
		image = setup("/objects/sword_normal", gp.tileSize, gp.tileSize);
		attackValue = 1;
		attackArea.width = 36;
		attackArea.height = 36;
		description = "[" + name + "]\nAn old sword.";
		price = 20;
		knockbackPower = 2;
		motion1_Duration = 5;
		motion2_Duration = 25;
	}

}
