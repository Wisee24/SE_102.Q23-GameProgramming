package entity.object;

import main.GamePanel;

public class OBJ_Axe extends OBJ {

	public static final String objName = "Woodcutter's Axe";
	
	public OBJ_Axe(GamePanel gp) {
		super(gp);
		type = Type.AXE;
		name = objName;
		image = setup("/objects/axe", gp.tileSize, gp.tileSize);
		attackValue = 2;
		attackArea.width = 30;
		attackArea.height = 30;
		description = "[" + name + "]\nA bit rusty but still \ncan cut some trees.";
		price = 75;
		knockbackPower = 10;
		motion1_Duration = 20;
		motion2_Duration = 40;
	}

}
